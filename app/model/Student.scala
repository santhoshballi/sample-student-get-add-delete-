package model

import play.api.libs.json.{Json, OFormat}

case class Student(id: Int, name: String, age: Int)

object Student {
  implicit val studentFormat:OFormat[Student] = Json.format[Student]
}