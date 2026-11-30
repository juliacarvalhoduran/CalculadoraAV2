package com.juliaduran.calculadoraav2.data.repository

import com.juliaduran.calculadoraav2.data.local.*
class BmiRepository(private val dao: BmiDao) {
 val history = dao.observe()
 suspend fun save(item: BmiEntity) = dao.insert(item)
 suspend fun delete(item: BmiEntity) = dao.delete(item)
}
