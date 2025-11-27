import React, {useEffect, useState} from 'react';
export default function App(){
  const [candidates, setCandidates] = useState([]);
  const [name, setName] = useState('');
  useEffect(()=> fetch('/api/candidates').then(r=>r.json()).then(setCandidates), []);
  const add = async ()=> {
    if(!name) return;
    await fetch('/api/candidates', {method:'POST', headers:{'Content-Type':'application/json'}, body:JSON.stringify({name})});
    setName(''); setCandidates(await (await fetch('/api/candidates')).json());
  };
  const vote = async (id) => {
    await fetch('/api/vote/'+id, {method:'POST'});
    setCandidates(await (await fetch('/api/candidates')).json());
  };
  return (<div style={{padding:20,fontFamily:'Arial'}}>
    <h2>Online Voting — Demo</h2>
    <div>
      <input placeholder='Candidate name' value={name} onChange={e=>setName(e.target.value)} />
      <button onClick={add}>Add</button>
    </div>
    <ul>
      {candidates.map(c=>(
        <li key={c.id}>{c.name} — Votes: {c.votes} <button onClick={()=>vote(c.id)}>Vote</button></li>
      ))}
    </ul>
  </div>);
}
