package sanchez.santiago.thecheezery_santiagosanchez.viewmodel

import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import sanchez.santiago.thecheezery_santiagosanchez.data.CombosDAO
import sanchez.santiago.thecheezery_santiagosanchez.domain.Combo

class CombosViewModel(private val dao: CombosDAO, private val context: Context) : ViewModel() {

    var combosState by mutableStateOf(listOf<Combo>())
        private set

    fun saveCombo(combo: Combo, productIds: List<Int>) {
        viewModelScope.launch {
            val id = dao.insertCombo(combo, productIds)
            if (id != -1L) {
                Toast.makeText(context, "Combo saved", Toast.LENGTH_SHORT).show()
                getAllCombos()
            } else {
                Toast.makeText(context, "Error saving combo", Toast.LENGTH_SHORT).show()
            }
        }
    }

    fun getAllCombos() {
        viewModelScope.launch {
            combosState = dao.getAllCombos()
        }
    }
}
