enum Categoria {
    Hardware,
    Software,
    Servicio
}

interface Facturable{
    calcularTotal(): number;
}

class Producto implements Facturable{
    public nombre: string;
    private precio: number;
    private categoria: Categoria;
    private unidades: number;

    constructor(nombre: string, precio: number, categoria: Categoria, unidades: number = 1){
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
        this.unidades = unidades;
    }

    calcularTotal(): number {
        return this.precio * this.unidades;
    }
}

class ProductoDigital extends Producto{
    private licencia: string;

    constructor(nombre: string, precio: number, licencia: string, unidades: number = 1){
        super(nombre, precio, Categoria.Software, unidades);
        this.licencia = licencia;
    }

    mostrar(){
        console.log("Office (Anuel) - 99 € ")
    }
}

function aplicarDescuento(total:number, descuento?:number){
    if(descuento === undefined){
        return total
    }
    else{
      return total - (total * descuento); 
    }
     
}