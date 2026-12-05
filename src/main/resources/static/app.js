const API = '/api';
let patients = [], doctors = [], appointments = [], bills = [];
const $ = (id) => document.getElementById(id);
const esc = (value) => String(value ?? '').replace(/[&<>"']/g, c => ({'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":'&#39;'}[c]));
const initials = (name='') => name.split(' ').filter(Boolean).slice(0,2).map(x=>x[0]).join('').toUpperCase();

async function request(path, options={}) {
  const response = await fetch(API + path, {
    headers: {'Content-Type':'application/json', ...(options.headers || {})},
    ...options
  });
  const text = await response.text();
  let data = null;
  try { data = text ? JSON.parse(text) : null; } catch { data = text; }
  if (!response.ok) throw new Error(data?.error || data?.message || `Request failed (${response.status})`);
  return data;
}
function toast(message, error=false) {
  const el = $('toast'); el.textContent = message; el.className = 'toast show' + (error ? ' error' : '');
  clearTimeout(toast.timer); toast.timer = setTimeout(()=>el.className='toast', 3200);
}
function showView(view) {
  document.querySelectorAll('.view').forEach(v=>v.classList.add('hidden'));
  $(view+'-view').classList.remove('hidden');
  document.querySelectorAll('.nav-item').forEach(b=>b.classList.toggle('active', b.dataset.view===view));
  const titles = {dashboard:['Overview','Good morning, Admin ✦',"Here's what's happening at your hospital today."],patients:['Patients','Patient management','Register and manage patient records.'],doctors:['Doctors','Doctor management','Manage your hospital medical team.'],appointments:['Appointments','Appointment management','Schedule and track patient visits.'],billing:['Billing','Billing & payments','Create and review patient bills.']};
  $('crumb').textContent=titles[view][0]; $('page-title').textContent=titles[view][1]; $('page-subtitle').textContent=titles[view][2];
  if(view==='patients') renderPatients();
  if(view==='doctors') renderDoctors();
  if(view==='appointments') renderAppointments();
  if(view==='billing') renderBills();
}
document.querySelectorAll('.nav-item').forEach(b=>b.addEventListener('click',()=>showView(b.dataset.view)));
function openModal(id) {
  if(id==='appointment-modal' || id==='bill-modal') fillPatientSelects();
  if(id==='appointment-modal') fillDoctorSelect();
  $(id).classList.remove('hidden');
}
function closeModal(id) { $(id).classList.add('hidden'); $(id).querySelector('form').reset(); }
async function loadAll() {
  try {
    [patients,doctors,appointments,bills] = await Promise.all([
      request('/patients'),request('/doctors'),request('/appointments'),request('/bills')
    ]);
    updateDashboard(); renderPatients(); renderDoctors(); renderAppointments(); renderBills();
  } catch(e) { toast('Could not load data: '+e.message, true); }
}
function updateDashboard() {
  $('stat-patients').textContent=patients.length;
  $('stat-doctors').textContent=doctors.length;
  $('stat-appointments').textContent=appointments.length;
  $('stat-bills').textContent=bills.length;
  const latest=[...appointments].sort((a,b)=>new Date(b.appointmentDateTime)-new Date(a.appointmentDateTime)).slice(0,5);
  $('recent-appointments').innerHTML=latest.length?appointmentTable(latest):'<div class="empty">No appointments yet. Create your first booking.</div>';
}
function renderPatients() {
  const q=($('patient-search')?.value||'').toLowerCase();
  const rows=patients.filter(p=>(p.name+' '+p.phone+' '+p.email).toLowerCase().includes(q));
  $('patients-table').innerHTML=rows.length?`<table><thead><tr><th>Patient</th><th>Age</th><th>Phone</th><th>Email</th></tr></thead><tbody>${rows.map(p=>`<tr><td><div class="person"><span class="mini-avatar">${esc(initials(p.name))}</span>${esc(p.name)}</div></td><td>${p.age}</td><td>${esc(p.phone)}</td><td>${esc(p.email||'—')}</td></tr>`).join('')}</tbody></table>`:'<div class="empty">No patient records found.</div>';
}
function renderDoctors() {
  $('doctors-grid').innerHTML=doctors.length?doctors.map(d=>`<div class="doctor-card"><div class="doctor-avatar">⚕</div><div><b>${esc(d.name)}</b><small>${esc(d.specialization)}</small><small>${esc(d.phone||'Phone not added')}</small></div></div>`).join(''):'<div class="empty">No doctors added yet.</div>';
}
function fmtDate(value) {
  if(!value) return '—';
  return new Date(value).toLocaleString([], {dateStyle:'medium',timeStyle:'short'});
}
function appointmentTable(rows) {
  return `<table><thead><tr><th>Patient</th><th>Doctor</th><th>Date & time</th><th>Status</th>${rows.some(a=>a.status==='BOOKED')?'<th>Action</th>':''}</tr></thead><tbody>${rows.map(a=>`<tr><td>${esc(a.patient?.name||'Patient')}</td><td>${esc(a.doctor?.name||'Doctor')}</td><td>${fmtDate(a.appointmentDateTime)}</td><td><span class="status ${a.status==='CANCELLED'?'cancelled':''}">${esc(a.status)}</span></td>${rows.some(x=>x.status==='BOOKED')?`<td>${a.status==='BOOKED'?`<button class="text-btn" onclick="cancelAppointment(${a.id})">Cancel</button>`:'—'}</td>`:''}</tr>`).join('')}</tbody></table>`;
}
function renderAppointments() {
  const sorted=[...appointments].sort((a,b)=>new Date(b.appointmentDateTime)-new Date(a.appointmentDateTime));
  $('appointments-table').innerHTML=sorted.length?appointmentTable(sorted):'<div class="empty">No appointments have been booked.</div>';
}
function renderBills() {
  $('bills-table').innerHTML=bills.length?`<table><thead><tr><th>Bill ID</th><th>Patient</th><th>Description</th><th>Amount</th><th>Status</th><th>Created</th></tr></thead><tbody>${[...bills].reverse().map(b=>`<tr><td>#${b.id}</td><td>${esc(b.patient?.name||'Patient')}</td><td>${esc(b.description||'—')}</td><td>₹${Number(b.amount).toLocaleString('en-IN',{minimumFractionDigits:2})}</td><td><span class="status">${esc(b.status)}</span></td><td>${fmtDate(b.createdAt)}</td></tr>`).join('')}</tbody></table>`:'<div class="empty">No bills generated yet.</div>';
}
function fillPatientSelects() {
  ['appointment-patient','bill-patient'].forEach(id=>$(id).innerHTML='<option value="">Select a patient</option>'+patients.map(p=>`<option value="${p.id}">${esc(p.name)} (#${p.id})</option>`).join(''));
}
function fillDoctorSelect() {
  $('appointment-doctor').innerHTML='<option value="">Select a doctor</option>'+doctors.map(d=>`<option value="${d.id}">${esc(d.name)} — ${esc(d.specialization)}</option>`).join('');
}
async function submitPatient(event) {
  event.preventDefault(); const f=new FormData(event.target);
  try { await request('/patients',{method:'POST',body:JSON.stringify({name:f.get('name'),age:Number(f.get('age')),phone:f.get('phone'),email:f.get('email')||null})}); closeModal('patient-modal'); await loadAll(); toast('Patient registered successfully'); }
  catch(e){toast(e.message,true);}
}
async function submitDoctor(event) {
  event.preventDefault(); const f=new FormData(event.target);
  try { await request('/doctors',{method:'POST',body:JSON.stringify({name:f.get('name'),specialization:f.get('specialization'),phone:f.get('phone')||null,email:f.get('email')||null})}); closeModal('doctor-modal'); await loadAll(); toast('Doctor added successfully'); }
  catch(e){toast(e.message,true);}
}
async function submitAppointment(event) {
  event.preventDefault(); const f=new FormData(event.target);
  try { await request('/appointments',{method:'POST',body:JSON.stringify({patientId:Number(f.get('patientId')),doctorId:Number(f.get('doctorId')),appointmentDateTime:f.get('appointmentDateTime'),reason:f.get('reason')||null})}); closeModal('appointment-modal'); await loadAll(); toast('Appointment booked successfully'); }
  catch(e){toast(e.message,true);}
}
async function submitBill(event) {
  event.preventDefault(); const f=new FormData(event.target);
  try { await request('/bills',{method:'POST',body:JSON.stringify({patientId:Number(f.get('patientId')),amount:Number(f.get('amount')),description:f.get('description')||null})}); closeModal('bill-modal'); await loadAll(); toast('Bill generated successfully'); }
  catch(e){toast(e.message,true);}
}
async function cancelAppointment(id) {
  if(!confirm('Cancel this appointment?')) return;
  try { await request(`/appointments/${id}/cancel`,{method:'PATCH'}); await loadAll(); toast('Appointment cancelled'); }
  catch(e){toast(e.message,true);}
}
$('today').textContent=new Date().toLocaleDateString([], {weekday:'short',day:'numeric',month:'short',year:'numeric'});
loadAll();
