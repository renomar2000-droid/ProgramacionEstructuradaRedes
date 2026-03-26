'''
Crear un programa que solicite:
 * -el nombre del cliente
 * -debe pedir la cantidad de productios compradoss,
 * que pida
 * el precio de cada producto, que clacule el total
 * aplique un descuento del 10% si el total es MAYOR a 1000 5% si el total es mayor mostrar el total final
 * Debe :
 * validar que cantidaees y precios sean positivos
 * Repetir hasta que los datos sean correcto y usar metodos
'''

def iniciar():
    solicitar_nombre_cliente()

def imprimir (nombre, total, total_con_descuento):
    pass

def solicitar_nombre_cliente ():
    nombre = solicitar_nombre_cliente()
    cantidad= solicitar_nombre_cliente('Ingrese cantidad de productoa')

    while True:
    nombre = input('Ingresa el Nombre: \n').strip()

    if nombre: # Valida si la cadena esta vacia con un false
        if validar_tamanio_cadena(nombre):   
            if not contiene_numeros(nombre):
            return nombre
        else:
            print('El nombre no puede contener números')           
        else:
            print('El nombre excede el tamaño')
    else:
        print('Esta Vacio')

def validar_tamanio_cadena (nombre):
    if len(nombre) > 0 and len(nombre)<=10:
        return True
    else:
        return False
   
def contiene_numeros ( nombre ):
    for caracter in nombre:
    if caracter.isdigit():
        return True
        return False

def solicitar_cantidad_productos ( mensaje ):
    while True:
        try:
            numero= int(input(mensaje))
            return True
        except ValueError:
            print('El valor debe ser un numero')


#invocacion de funciones
iniciar()
