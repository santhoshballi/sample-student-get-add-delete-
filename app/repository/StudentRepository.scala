package repository

import model.Student
import scala.collection.mutable

object StudentRepository {
  private val students = mutable.Map[Int, Student]()
  private var currentId = 0

  def addStudent(name: String, age: Int): Student = {
    currentId += 1
    val student = Student(currentId, name, age)
    students += (student.id -> student)
    student
  }

  def getStudent(id:Int): Option[Student]= students.get(id)
  def deleteStudent(id:Int):Boolean= students.remove(id).isDefined
  def getAllStudents: Seq[Student] = students.values.toSeq

}
