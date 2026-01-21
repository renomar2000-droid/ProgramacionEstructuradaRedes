nombre = int ("Introduce el nombre")
horas_traba = int (input("Intoduce las horas trabajadas"))
cuota_Por_hora = float (input("Introduce cuota por hora"))

 
 #Estructuras de control multiplr para desicion 
horas_extra = 0
sueldo =0

if horas_traba > 40:
    horas_extra =horas_extra - 40
    sueldo = sueldo * cuota_Por_hora + cuota_Por_hora * 2
elif horas_traba > 0:
    sueldo= horas_traba* cuota_Por_hora
else: 
    print ("HORAS TRABAJADAS NO VALIDAS")

salida = f""""
=====Nomina====
Nombre: (nombre)
Horas Trabajadas: (horas_Traba)
Horas extra : (horas_extra)
"""