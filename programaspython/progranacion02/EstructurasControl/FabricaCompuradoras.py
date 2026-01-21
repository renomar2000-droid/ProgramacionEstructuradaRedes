#solicitar los valores

num_computadoras = int(input('Introduce el número de computadoras'))
precio = int(input('Introduce el precio de las computadoras'))

#calculo total

total= num_computadoras*precio

#validacion

if num_computadoras  < 5:
    descuento = total*0.10
    subtotal =  total-descuento
    porcentaje = '10%' 

elif num_computadoras>=5 and num_computadoras < 10: 
    descuento = total*0.20
    subtotal =  total-descuento
    porcentaje = '20%'

else: 
    descuento = total*0.40
    subtotal =  total-descuento
    porcentaje = '40%'

salida= f'''
=====TICKET=====
Subtotal: $ {subtotal} 
Descuento: $ {descuento *100}
Porcentaje: $ {porcentaje}
Total: $  total {total}
'''

print(salida)



