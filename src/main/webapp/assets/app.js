
function calcCalories(){
  const g=document.getElementById('gender')?.value||'M';
  const age=parseInt(document.getElementById('age')?.value||'0');
  const weight=parseFloat(document.getElementById('weight')?.value||'0');
  const height=parseInt(document.getElementById('height')?.value||'0');
  const activity=parseFloat(document.getElementById('activity')?.value||'1.55');
  if(!weight || !height || !age){ return; }
  let bmr=10*weight+6.25*height-5*age+(g==='M'?5:-161);
  let tdee=Math.round(bmr*activity);
  const protein=Math.round(weight*1.6);
  const fat=Math.round((tdee*0.25)/9);
  const carbs=Math.round((tdee-(protein*4+fat*9))/4);
  const box=document.getElementById('calcResult');
  if(box){ box.innerHTML=`<div class="card"><b>Ккал/день:</b> ${tdee}<br><b>Белки:</b> ${protein} г, <b>Жиры:</b> ${fat} г, <b>Углеводы:</b> ${carbs} г</div>`; }
}

function addIngredientRow(){
  const wrap=document.getElementById('ingList');
  if(!wrap) return;
  const first=wrap.querySelector('.ing-row');
  if(!first){
    const div=document.createElement('div');
    div.className='row mb ing-row';
    div.innerHTML = `
      <select name="foodId"></select>
      <input name="amountG" type="number" step="0.1" placeholder="граммы"/>
      <button type="button" class="btn btn-danger btn-small" onclick="this.parentElement.remove()">Удалить</button>`;
    wrap.appendChild(div);
    return;
  }
  const row=document.createElement('div');
  row.className='row mb ing-row';
  row.innerHTML = first.innerHTML;
  const sel=row.querySelector('select[name="foodId"]');
  const inp=row.querySelector('input[name="amountG"]');
  if(sel) sel.selectedIndex = 0;
  if(inp) inp.value='';
  wrap.appendChild(row);
}

function toggleItemSelect(){
  const type=document.getElementById('itemType')?.value||'FOOD';
  const foodSel=document.getElementById('foodSelect');
  const recipeSel=document.getElementById('recipeSelect');
  if(foodSel){
    foodSel.style.display = type==='FOOD' ? '' : 'none';
    const sf = foodSel.querySelector('select[name="itemId"]') || foodSel.querySelector('select[name="foodId"]');
    if(sf){ sf.name = 'itemId'; sf.disabled = (type!=='FOOD'); }
  }
  if(recipeSel){
    recipeSel.style.display = type==='RECIPE' ? '' : 'none';
    const sr = recipeSel.querySelector('select[name="itemId"]') || recipeSel.querySelector('select[name="foodId"]') || recipeSel.querySelector('select');
    if(sr){ sr.name = 'itemId'; sr.disabled = (type!=='RECIPE'); }
  }
}
document.addEventListener('DOMContentLoaded', function(){ if(document.getElementById('itemType')) toggleItemSelect(); });
