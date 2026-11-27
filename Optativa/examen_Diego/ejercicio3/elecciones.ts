enum Partido {
    AZUL,
    VERDE,
    MORADO
}
interface Votable{
    votar():boolean;
}


class Candidato implements Votable{
    public nombre : string;
    private dni : string;
    private edad : number;
    private haVotado : boolean;

    constructor (nombre : string, dni :string,edad:number,haVotado:boolean = false){
        this.nombre = nombre;
        this.dni = dni;
        this.edad = edad;
        this.haVotado = haVotado;
    }

    votar(){
        if(this.edad >= 18 && this.haVotado == false){
            this.haVotado = true;
            return true;
        }
        else{
            return false;
        }
    }
}

class Urna<Votante>{
    //private lista : Array<Votante>;

    introducri(x : Votante){
        //añado a la lista
    }
    total(){
        console.log("hay un total de lista.lenght de papeletas")
    }
}
