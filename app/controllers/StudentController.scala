package controllers

import play.api.mvc._
import play.api.libs.json._
import javax.inject._
import repository.StudentRepository
import model.Student

@Singleton
class StudentController @Inject()(cc: ControllerComponents) extends AbstractController(cc) {
  implicit val studentFormat: OFormat[Student] = Json.format[Student]

  def addStudent(): Action[JsValue] = Action(parse.json) { request =>
    println(s"I am inside add student ")
    val name = (request.body \ "name").as[String]
    val age = (request.body \ "age").as[Int]
    val student = StudentRepository.addStudent(name, age)
    Ok(Json.toJson(student))
  }

  def getStudent(id: Int): Action[AnyContent] = Action {
    StudentRepository.getStudent(id) match {
      case Some(student) => Ok(Json.toJson(student))
      case None => NotFound(Json.obj("error" -> "Student not found"))
    }
  }

  def deleteStudent(id: Int): Action[AnyContent] = Action {
    if (StudentRepository.deleteStudent(id))
      Ok(Json.obj("status" -> "deleted"))
    else
      NotFound(Json.obj("error" -> "Student not found"))
  }

  def getAllStudents(): Action[AnyContent] = Action {
    Ok(Json.toJson(StudentRepository.getAllStudents))
  }
}
