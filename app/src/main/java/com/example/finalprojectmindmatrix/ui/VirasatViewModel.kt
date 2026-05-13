package com.example.finalprojectmindmatrix.ui

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import com.example.finalprojectmindmatrix.data.HeritageSite
import com.example.finalprojectmindmatrix.data.SiteData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class CheckInRecord(
    val siteId: String,
    val timestamp: Long,
    val nameEn: String,
    val nameKn: String,
    val districtEn: String,
    val districtKn: String
)

class VirasatViewModel(application: Application) : AndroidViewModel(application) {

    private val sharedPrefs = application.getSharedPreferences("virasat_prefs", Context.MODE_PRIVATE)

    private val _isKannada = MutableStateFlow(sharedPrefs.getBoolean("is_kannada", false))
    val isKannada: StateFlow<Boolean> = _isKannada.asStateFlow()

    private val _visitedSites = MutableStateFlow<List<CheckInRecord>>(loadVisitedSites())
    val visitedSites: StateFlow<List<CheckInRecord>> = _visitedSites.asStateFlow()

    private val _unlockedFacts = MutableStateFlow<Set<String>>(loadUnlockedFacts())
    val unlockedFacts: StateFlow<Set<String>> = _unlockedFacts.asStateFlow()

    val allSites = SiteData.sites

    fun toggleLanguage() {
        val newVal = !_isKannada.value
        _isKannada.value = newVal
        sharedPrefs.edit().putBoolean("is_kannada", newVal).apply()
    }

    fun checkIn(site: HeritageSite) {
        if (_visitedSites.value.any { it.siteId == site.id }) return
        
        val record = CheckInRecord(
            siteId = site.id,
            timestamp = System.currentTimeMillis(),
            nameEn = site.nameEn,
            nameKn = site.nameKn,
            districtEn = site.district,
            districtKn = site.districtKn
        )
        val newList = _visitedSites.value + record
        _visitedSites.value = newList
        saveVisitedSites(newList)
    }

    fun unlockFact(siteId: String) {
        val newSet = _unlockedFacts.value + siteId
        _unlockedFacts.value = newSet
        sharedPrefs.edit().putStringSet("unlocked_facts", newSet).apply()
    }

    private fun loadVisitedSites(): List<CheckInRecord> {
        val count = sharedPrefs.getInt("visited_count", 0)
        val list = mutableListOf<CheckInRecord>()
        for (i in 0 until count) {
            val id = sharedPrefs.getString("v_id_$i", "") ?: ""
            if (id.isNotEmpty()) {
                list.add(
                    CheckInRecord(
                        siteId = id,
                        timestamp = sharedPrefs.getLong("v_ts_$i", 0L),
                        nameEn = sharedPrefs.getString("v_ne_$i", "") ?: "",
                        nameKn = sharedPrefs.getString("v_nk_$i", "") ?: "",
                        districtEn = sharedPrefs.getString("v_de_$i", "") ?: "",
                        districtKn = sharedPrefs.getString("v_dk_$i", "") ?: ""
                    )
                )
            }
        }
        return list
    }

    private fun saveVisitedSites(sites: List<CheckInRecord>) {
        val editor = sharedPrefs.edit()
        editor.putInt("visited_count", sites.size)
        sites.forEachIndexed { i, record ->
            editor.putString("v_id_$i", record.siteId)
            editor.putLong("v_ts_$i", record.timestamp)
            editor.putString("v_ne_$i", record.nameEn)
            editor.putString("v_nk_$i", record.nameKn)
            editor.putString("v_de_$i", record.districtEn)
            editor.putString("v_dk_$i", record.districtKn)
        }
        editor.apply()
    }

    private fun loadUnlockedFacts(): Set<String> {
        return sharedPrefs.getStringSet("unlocked_facts", emptySet()) ?: emptySet()
    }
}
