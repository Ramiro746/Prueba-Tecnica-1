<script setup>
import { ref, onMounted } from 'vue';

const coches = ref([]);
const marcas = ref([]);

const cocheEditandoId = ref(null);

const modelo = ref('');
const año = ref('');
const precio = ref('');
const color = ref('');
const numPuertas = ref('');
const combustible = ref('');
const marcaId = ref('');
const modales = ref({
    coche: false,
    marca: false,
    editar: false
})

const nombreMarca = ref('')


onMounted(async() => {
    try{
        const respuesta = await fetch('http://localhost:8080/coches')
        coches.value = await respuesta.json();
        console.log("Coches", coches.value)
        console.log("Id de coches", coches.id.value)
    }catch(err){
        console.error("Error al cargar los coches: "+ err)
    }

    try{
        const respuesta = await fetch('http://localhost:8080/marcas')
        marcas.value = await respuesta.json();
        console.log("Marcas:", marcas.value)
    }catch(err){
        console.error("Error al cargar las marcas: "+ err)
    }
})
function obtenerNombreMarca(id){
    const marca = marcas.value.find(m => m.id === id);
    return marca ? marca.nombre : "Desconocida";
}

function abrirModal(nombre){
    modales.value[nombre]= true;
}

function abrirModalEditar(coche) {
    modelo.value = coche.modelo;
    año.value = coche.año;
    precio.value = coche.precio;
    color.value = coche.color;
    numPuertas.value = coche.numPuertas;
    combustible.value = coche.combustible;
    marcaId.value = coche.marcaId;

    cocheEditandoId.value = coche.id; // 👈 GUARDAR ID
    modales.value.editar = true;
}

function cerrarModal(nombre){
    modales.value[nombre]= false;
    if (nombre === 'coche') {
        limiparForm(); // Función de limpieza para Coche (la que ya tienes, pero renombrada)
    } else if (nombre === 'marca') {
        limiparForm(); // Nueva función de limpieza para Marca
    }
}

function limiparForm(){
    modelo.value = '';
    año.value = '';
    precio.value = '';
    color.value = '';
    numPuertas.value = '';
    combustible.value = '';
    marcaId.value = '';
}

async function crearCoche() {
    try{
        const respuesta = await fetch('http://localhost:8080/coches',{
            headers:{ 'Content-Type': 'application/json' },
            method: 'POST',
            body: JSON.stringify({
                modelo: modelo.value,
                año: año.value,
                precio: precio.value,
                color: color.value,
                numPuertas: numPuertas.value,
                combustible:combustible.value,
                marcaId:marcaId.value
            })
            
        })

        if (respuesta.ok){
            const nuevoCoche = await respuesta.json();
            coches.value.push(nuevoCoche);
            alert('Coche creado');
            cerrarModal('coche');
        }
    }catch(err){
        console.error("Error al crear coche" + err);
        alert('Error al crear el coche')
    }
}

async function crearMarca() {
    try{
        const respuesta = await fetch('http://localhost:8080/marcas',{
            headers:{ 'Content-Type': 'application/json' },
            method: 'POST',
            body: JSON.stringify({
                nombre: nombreMarca.value //el primero tiene que coincidir con el nombre de la variable que pusimos en la entidad "nombre" y no nombreMarca
            })
        })

        if (respuesta.ok){
            const nuevaMarca = await respuesta.json();
            marcas.value.push(nuevaMarca);
            alert('Marca creada');
            console.log("Marcas", marcas.value)
            cerrarModal('marca');
        }
    }catch(err){
        console.error("Error al crear marca" + err);
        alert('Error al crear el marca')
    }
}

async function borrarCoche(id) {
    try{
        const respuesta = await fetch(`http://localhost:8080/coches/${id}`,{
            method: 'DELETE'
        });

        if(respuesta.ok){
            coches.value = coches.value.filter(c => c.id !== id);
            //el nuevo array "c" es idéntico al original, pero sin el coche que tiene el ID que se acaba de eliminar.
            alert('Coche eliminado');
        }
    }catch(err){
        console.error("Error al borrar coche: "+ err);
    }
}

async function editarCoche(id) {
    try{
        const respuesta = await fetch(`http://localhost:8080/coches/${id}`,{
            method: 'PUT',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({
                modelo: modelo.value,
                año: año.value,
                precio: precio.value,
                color: color.value,
                numPuertas: numPuertas.value,
                combustible:combustible.value,
                marcaId:Number(marcaId.value)
            })
        });

        if(respuesta.ok){
            const cocheAct = await respuesta.json();
            
            const index = coches.value.findIndex(c => c.id === id);
            if( index !== -1){
                coches.value[index] = cocheAct;
            }

            alert('Coche Actualizado')
        }

    }catch(err){
        console.error("Error al editar coche: "+ err);
    }
}
</script>
<template>
    <div>  
        <h1>Lista de coches</h1>    
    </div>
    <div>
        <button @click="abrirModal('coche')">Agregar Coche</button>
        <button @click="abrirModal('marca')">Agregar Marca</button>
    </div>

    <!--Modal para Coche nuevo-->
    <div v-if="modales.coche" @click="cerrarModal('coche')" class="modal-overlay">
        <div class="modal-content" @click.stop>
            <div class="modal-header">
                <h2>Nuevo Coche</h2>
                <button class="btn-cerrar" @click="cerrarModal('coche')">&times;</button>    
            </div>

            <form @submit.prevent="crearCoche" class="modal-body">
                <div class="form-group">
                    <label>Modelo</label>
                    <input v-model="modelo" type="text" required/>
                </div>
                <div class="form-group">
                    <label>Año</label>
                    <input v-model="año" type="number" required/>
                </div>
                <div class="form-group">
                    <label>Precio</label>
                    <input v-model="precio" type="number" step="0.01" required/>
                </div>
                <div class="form-group">
                    <label>Color</label>
                    <input v-model="color" type="text" required/>
                </div>
                <div class="form-group">
                    <label>Numero de Puertas</label>
                    <input v-model="numPuertas" type="number" required/>
                </div>
                <div class="form-group">
                    <label>Combustible</label>
                   <select v-model="combustible" required>
                        <option value="">Selecciona...</option>
                        <option value="Gasolina">Gasolina</option>
                        <option value="Diesel">Diesel</option>
                        <option value="Electrico">Electrico</option>
                        <option value="Hibrido">Hibrido</option>
                   </select>
                </div>
                <div class="form-group">
                    <label>Marca</label>
                    <select v-model="marcaId" required>
                        <option value="">Selecciona una marca...</option>
                        <option v-for="marca in marcas" :key="marca.id" :value="marca.id">
                            {{ marca.nombre }}
                        </option>
                   </select>
                </div>

                <div class="modal-footer">
                    <button @click="cerrarModal">Cancelar</button>
                    <button type="submit">Guardar</button>
                </div>
                
            </form>
        </div>
    </div>


    <!--Modal para Marca nueva-->
    <div v-if="modales.marca" @click="cerrarModal('marca')" class="modal-overlay">
        <div class="modal-content" @click.stop>
            <div class="modal-header">
                <h2>Nueva Marca</h2>
                <button class="btn-cerrar" @click="cerrarModal('marca')">&times;</button>    
            </div>

            <form @submit.prevent="crearMarca" class="modal-body">
                <div class="form-group">
                    <label>Nombre Marca</label>
                    <input v-model="nombreMarca" type="text" required/>
                </div>

                 <div class="modal-footer">
                    <button @click="cerrarModal">Cancelar</button>
                    <button type="submit">Guardar</button>
                </div>
            </form>
        </div>
    </div>


    <!--Modal para editar Coche-->
    <div v-if="modales.editar" @click="cerrarModal('editar')" class="modal-overlay">
        <div class="modal-content" @click.stop>
            <div class="modal-header">
                <h2>Nuevo Coche</h2>
                <button class="btn-cerrar" @click="cerrarModal('editar')">&times;</button>    
            </div>

            <form @submit.prevent="editarCoche(cocheEditandoId)" class="modal-body">
                <div class="form-group">
                    <label>Modelo</label>
                    <input v-model="modelo" type="text" required/>
                </div>
                <div class="form-group">
                    <label>Año</label>
                    <input v-model="año" type="number" required/>
                </div>
                <div class="form-group">
                    <label>Precio</label>
                    <input v-model="precio" type="number" step="0.01" required/>
                </div>
                <div class="form-group">
                    <label>Color</label>
                    <input v-model="color" type="text" required/>
                </div>
                <div class="form-group">
                    <label>Numero de Puertas</label>
                    <input v-model="numPuertas" type="number" required/>
                </div>
                <div class="form-group">
                    <label>Combustible</label>
                   <select v-model="combustible" required>
                        <option value="">Selecciona...</option>
                        <option value="Gasolina">Gasolina</option>
                        <option value="Diesel">Diesel</option>
                        <option value="Electrico">Electrico</option>
                        <option value="Hibrido">Hibrido</option>
                   </select>
                </div>
                <div class="form-group">
                    <label>Id Marca</label>
                    <select v-model="marcaId" required>
                        <option value="">Selecciona una marca...</option>
                        <option v-for="marca in marcas" :key="marca.id" :value="marca.id">
                            {{ marca.nombre }}
                        </option>
                   </select>
                </div>

                <div class="modal-footer">
                    <button @click="cerrarModal">Cancelar</button>
                    <button type="submit">Guardar</button>
                </div>
                
            </form>
        </div>
    </div>

    <div>
        <table>
            <thead>
                <tr>
                    <th>Modelo</th>
                    <th>Año</th>
                    <th>Precio</th>
                    <th>Color</th>
                    <th>Numero Puertas</th>
                    <th>Combustible</th>
                    <th>Marca</th>
                </tr>
            </thead>
            <tbody>
                <tr v-for="coche in coches" :key="coche.id">
                    <td>{{ coche.modelo }}</td>
                    <td>{{ coche.año }}</td>
                    <td>{{ coche.precio }}€</td>
                    <td>{{ coche.color }}</td>
                    <td>{{ coche.numPuertas }}</td>
                    <td>{{ coche.combustible }}</td>
                    <td>{{ obtenerNombreMarca(coche.marcaId)}}</td>
                    <td>
                        <button @click="borrarCoche(coche.id)" class="btn-eliminar">Eliminar</button>
                    </td>
                    <td>
                        <button @click="abrirModalEditar(coche)" class="btn-eliminar">Editar</button>
                    </td>
                </tr>
            </tbody>
        </table>
    </div>
</template>
<style scoped>
    /* Modal */
.modal-overlay {
    position: fixed;
    top: 0;
    left: 0;
    width: 100%;
    height: 100%;
    background-color: rgba(0, 0, 0, 0.5);
    display: flex;
    justify-content: center;
    align-items: center;
    z-index: 1000;
}

.modal-content {
    background: white;
    padding: 0;
    border-radius: 8px;
    width: 90%;
    max-width: 500px;
    max-height: 90vh;
    overflow-y: auto;
    box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
}

.modal-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding: 20px;
    border-bottom: 1px solid #eee;
}
</style>