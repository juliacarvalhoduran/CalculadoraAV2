package com.juliaduran.calculadoraav2.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import com.juliaduran.calculadoraav2.data.local.*
import com.juliaduran.calculadoraav2.data.repository.BmiRepository
import com.juliaduran.calculadoraav2.domain.Calculations
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class BmiState(val weight: String = "", val height: String = "", val result: Double? = null, val error: String? = null, val saved: Boolean = false, val busy: Boolean = false)
class BmiViewModel(app: Application): AndroidViewModel(app) {
 private val db = Room.databaseBuilder(app, BmiDatabase::class.java, "bmi.db").build()
 private val repository = BmiRepository(db.dao())
 private val _state = MutableStateFlow(BmiState())
 val state = _state.asStateFlow()
  private val _historyError = MutableStateFlow<String?>(null)
 val historyError = _historyError.asStateFlow()
 val history = repository.history.catch { _historyError.value = "Não foi possível consultar o histórico."; emit(emptyList()) }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
 fun weight(v: String) { if (!_state.value.busy) _state.update { it.copy(weight=v,result=null,error=null,saved=false) } }
 fun height(v: String) { if (!_state.value.busy) _state.update { it.copy(height=v,result=null,error=null,saved=false) } }
 fun calculate() {
  val s = _state.value
  if (s.busy) return
  val p = Calculations.parse(s.weight); val a = Calculations.parse(s.height)
  val result = if (p != null && a != null) runCatching { Calculations.bmi(p,a) }.getOrNull() else null
  _state.update { it.copy(result=result, error=if(result==null) "Informe peso e altura positivos e válidos." else null, saved=it.saved && result == it.result) }
 }
 fun save() {
  val s = _state.value; val result = s.result ?: return
  if(s.saved || s.busy) return
  _state.update { it.copy(busy=true) }
  viewModelScope.launch {
   try { repository.save(BmiEntity(weight=Calculations.parse(s.weight)!!,height=Calculations.parse(s.height)!!,bmi=result)); _state.update { it.copy(saved=true,busy=false,error=null) } }
   catch(e: Exception) { if(e is kotlinx.coroutines.CancellationException) throw e; _state.update { it.copy(busy=false,error="Não foi possível salvar. Tente novamente.") } }
  }
 }
 fun delete(item: BmiEntity) { viewModelScope.launch { try { repository.delete(item); _historyError.value=null } catch(e: Exception) { if(e is kotlinx.coroutines.CancellationException) throw e; _historyError.value="Não foi possível excluir." } } }
}
