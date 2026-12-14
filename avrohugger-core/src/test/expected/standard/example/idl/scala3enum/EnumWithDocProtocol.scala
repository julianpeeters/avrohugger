/** MACHINE-GENERATED FROM AVRO SCHEMA. DO NOT EDIT DIRECTLY */
package example.idl

sealed trait EnumWithDocProtocol

final case class Paint(color: example.idl.Color) extends EnumWithDocProtocol

/**
 * The colors a Paint can have.
 * Second line of doc.
 */
enum Color { case RED, GREEN }
