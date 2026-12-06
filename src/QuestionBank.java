import java.util.Random;

public class QuestionBank {

    private static Question[] todasLasPreguntas;

    public QuestionBank() {
        if (todasLasPreguntas == null) {
            cargarPreguntas();
        }
    }

    private void cargarPreguntas() {
        todasLasPreguntas = new Question[40];

        todasLasPreguntas[0] = new Question("¿Cuál es el método más efectivo y recomendado para entrenar a un gato?", "Como entrenar a tu gato", new Answer[]{
                new Answer('A', "El castigo físico suave cuando hace algo mal.", false),
                new Answer('B', "El refuerzo positivo mediante premios, caricias o juego.", true),
                new Answer('C', "Ignorarlo por completo hasta que obedezca por aburrimiento.", false)
        });
        todasLasPreguntas[1] = new Question("¿Cuánto tiempo debe durar aproximadamente una sesión de entrenamiento con un gato?", "Como entrenar a tu gato", new Answer[]{
                new Answer('A', "Entre 30 y 45 minutos seguidos.", false),
                new Answer('B', "Entre 5 y 10 minutos para evitar que pierda el interés.", true),
                new Answer('C', "Al menos una hora al día sin descansos.", false)
        });
        todasLasPreguntas[2] = new Question("¿Qué herramienta es muy útil para marcar el instante exacto en que el gato realiza la conducta deseada?", "Como entrenar a tu gato", new Answer[]{
                new Answer('A', "Un silbato ultrasónico.", false),
                new Answer('B', "Un pulverizador con agua.", false),
                new Answer('C', "Un clicker de adiestramiento.", true)
        });
        todasLasPreguntas[3] = new Question("¿Qué debes hacer inmediatamente después de que suene el clicker durante el entrenamiento?", "Como entrenar a tu gato", new Answer[]{
                new Answer('A', "Darle una recompensa comestible o premio. ", true),
                new Answer('B', "Repetir la orden en voz alta tres veces.", false),
                new Answer('C', "Dar por terminada la sesión del día.", false)
        });
        todasLasPreguntas[4] = new Question("¿Cuál es el mejor momento del día para entrenar a un gato?", "Como entrenar a tu gato", new Answer[]{
                new Answer('A', "Justo después de que haya comido una ración grande.", false),
                new Answer('B', "Antes de su hora habitual de comida, cuando tiene algo de apetito.", true),
                new Answer('C', "Mientras está durmiendo profundamente para despertarlo con energía.", false)
        });
        todasLasPreguntas[5] = new Question("Si quieres evitar que tu gato arañe el sofá, ¿cuál es la mejor estrategia?", "Como entrenar a tu gato", new Answer[]{
                new Answer('A', "Frotar su nariz contra el sofá cada vez que lo haga.", false),
                new Answer('B', "Colocar un rascador estable cerca del sofá y premiarlo cuando lo use. ", true),
                new Answer('C', "Quitarle las uñas mediante cirugía.", false)
        });
        todasLasPreguntas[6] = new Question("¿Cómo se debe actuar si un gato muerde o araña las manos durante el juego?", "Como entrenar a tu gato", new Answer[]{
                new Answer('A', "Mover las manos más rápido para cansarlo.", false),
                new Answer('B', "Detener el juego de inmediato, quedarse quieto y redirigir su atención a un juguete. ", true),
                new Answer('C', "Darle un golpe ligero en el hocico.", false)
        });
        todasLasPreguntas[7] = new Question("¿Qué característica deben tener los premios utilizados en el adiestramiento felino?", "Como entrenar a tu gato", new Answer[]{
                new Answer('A', "Ser trozos grandes para que tarde en masticarlos.", false),
                new Answer('B', "Ser muy pequeños, blandos y de alto valor palatable.", true),
                new Answer('C', "Ser exactamente iguales a su pienso seco habitual.", false)
        });
        todasLasPreguntas[8] = new Question("Para acostumbrar a un gato al transportín sin estrés, ¿qué se recomienda hacer?", "Como entrenar a tu gato", new Answer[]{
                new Answer('A', "Guardarlo en el trastero y sacarlo solo el día que toca ir al veterinario.", false),
                new Answer('B', "Meter al gato a la fuerza rápidamente antes de que se dé cuenta.", false),
                new Answer('C', "Dejar el transportín abierto en casa como una cama más, con premios y mantas dentro.", true)
        });
        todasLasPreguntas[9] = new Question("¿Cómo entiende mejor un gato las órdenes verbales?", "Como entrenar a tu gato", new Answer[]{
                new Answer('A', "Usando frases largas y explicándole por qué debe hacerlo.", false),
                new Answer('B', "Usando palabras cortas, siempre iguales y asociadas a un gesto visual.", true),
                new Answer('C', "Gritando para demostrar autoridad sobre él.", false)
        });
        todasLasPreguntas[10] = new Question("¿Qué indica que un gato está cansado o frustrado durante el entrenamiento?", "Como entrenar a tu gato", new Answer[]{
                new Answer('A', "Mueve la cola rápidamente de un lado a otro y aplana las orejas hacia atrás.", true),
                new Answer('B', "Ronronea fuertemente y frota su cabeza contra tus piernas.", false),
                new Answer('C', "Se tumba boca arriba mostrando el abdomen relajado.", false)
        });
        todasLasPreguntas[11] = new Question("¿Cuál es el primer paso para enseñar a un gato a usar un arnés y correa?", "Como entrenar a tu gato", new Answer[]{
                new Answer('A', "Ponérselo y sacarlo directamente a un parque con perros.", false),
                new Answer('B', "Dejar que huela el arnés y ponérselo en casa durante pocos minutos con premios. ", true),
                new Answer('C', "Atarlo a una pata de la mesa para que se acostumbre a la tirantez.", false)
        });
        todasLasPreguntas[12] = new Question("¿Dónde debe ubicarse el arenero para facilitar que el gato lo use correctamente?", "Como entrenar a tu gato", new Answer[]{
                new Answer('A', "Justo al lado de sus platos de comida y agua.", false),
                new Answer('B', "En un lugar tranquilo, accesible y alejado de ruidos fuertes. ", true),
                new Answer('C', "En un balcón exterior cerrado con llave.", false)
        });
        todasLasPreguntas[13] = new Question("Si un gato hace sus necesidades fuera del arenero, ¿qué es lo primero que debes hacer?", "Como entrenar a tu gato", new Answer[]{
                new Answer('A', "Castigarlo encerrándolo en el baño.", false),
                new Answer('B', "Descartar un problema médico con el veterinario y revisar la limpieza del arenero. ", true),
                new Answer('C', "Cambiar el tipo de arena todos los días sin avisar.", false)
        });
        todasLasPreguntas[14] = new Question("¿Cómo se enseña el truco de \"chocar los cinco\" (high five) a un gato?", "Como entrenar a tu gato", new Answer[]{
                new Answer('A', "Levantándole la pata a la fuerza repetidas veces.", false),
                new Answer('B', "Premiar cualquier levantamiento espontáneo de su pata hacia tu mano abierta. ", true),
                new Answer('C', "Esperando a que lo haga solo sin darle ningún incentivo.", false)
        });
        todasLasPreguntas[15] = new Question("¿Por qué no funciona el pulverizador de agua para educar a un gato?", "Como entrenar a tu gato", new Answer[]{
                new Answer('A', "Porque a todos los gatos les encanta mojarse.", false),
                new Answer('B', "Porque asocia el castigo contigo y genera miedo o estrés, no aprendizaje. ", true),
                new Answer('C', "Porque el agua estropea su sentido del olfato.", false)
        });
        todasLasPreguntas[16] = new Question("¿Qué técnica consiste en guiar al gato con un premio o puntero hacia una posición concreta?", "Como entrenar a tu gato", new Answer[]{
                new Answer('A', "Luring o guiado.", true),
                new Answer('B', "Inundación sensorial.", false),
                new Answer('C', "Extinción operante.", false)
        });
        todasLasPreguntas[17] = new Question("¿A qué edad se puede empezar a entrenar a un gato?", "Como entrenar a tu gato", new Answer[]{
                new Answer('A', "Únicamente cuando cumple los dos años de edad.", false),
                new Answer('B', "Desde que es un cachorro (alrededor de las 8 semanas) y durante toda su vida. ", true),
                new Answer('C', "Solo durante su primer año de vida.", false)
        });
        todasLasPreguntas[18] = new Question("¿Qué debes hacer si el gato no entiende un ejercicio nuevo?", "Como entrenar a tu gato", new Answer[]{
                new Answer('A', "Repetir el mismo paso veinte veces seguidas hasta que acierte.", false),
                new Answer('B', "Dividir el comportamiento en pasos más pequeños y sencillos. ", true),
                new Answer('C', "Cambiar de gato porque no tiene capacidad de aprendizaje.", false)
        });
        todasLasPreguntas[19] = new Question("¿Cuál es la regla de oro para finalizar cualquier sesión de entrenamiento felino?", "Como entrenar a tu gato", new Answer[]{
                new Answer('A', "Terminar siempre con un ejercicio fácil que el gato domine para acabar con éxito. ", true),
                new Answer('B', "Terminar justo cuando el gato comete un error.", false),
                new Answer('C', "Dejar de darle premios durante las últimas tres repeticiones.", false)
        });
        todasLasPreguntas[20] = new Question("¿Qué función cumple el olfateo durante los paseos diarios de un perro?", "Como hacer feliz a un perro", new Answer[]{
                new Answer('A', "Es una pérdida de tiempo que retrasa el ejercicio físico.", false),
                new Answer('B', "Proporciona estimulación mental vital y reduce sus niveles de estrés.", true),
                new Answer('C', "Hace que el perro se vuelva más territorial y agresivo.", false)
        });
        todasLasPreguntas[21] = new Question(" ¿Por qué es importante mantener una rutina diaria estable para un perro?", "Como hacer feliz a un perro", new Answer[]{
                new Answer('A', "Porque les da seguridad, previsibilidad y reduce la ansiedad.", true),
                new Answer('B', "Porque así no necesitan salir a pasear los fines de semana.", false),
                new Answer('C', "Porque evita que tengan que beber agua durante la noche.", false)
        });
        todasLasPreguntas[22] = new Question("¿Qué tipo de juguetes son ideales para combatir el aburrimiento cuando el perro está solo?", "Como hacer feliz a un perro", new Answer[]{
                new Answer('A', "Juguetes interactivos rellenables de comida (como tipo Kong) o alfombras olfativas. ", true),
                new Answer('B', "Pelotas muy pequeñas que pueda tragarse fácilmente.", false),
                new Answer('C', "Palos de madera astillados recogidos de la calle.", false)
        });
        todasLasPreguntas[23] = new Question("¿Cuál es una señal clara de que un perro está relajado y feliz?", "Como hacer feliz a un perro", new Answer[]{
                new Answer('A', "Tiene el cuerpo rígido, la mirada fija y la cola muy alta y tensa.", false),
                new Answer('B', "Mantiene una postura corporal suelta, la boca ligeramente abierta y mueve la cola de forma amplia.", true),
                new Answer('C', "Se lame el hocico constantemente y bosteza mientras intenta alejarse.", false)
        });
        todasLasPreguntas[24] = new Question("¿Cómo influye el ejercicio físico en el bienestar de un perro?", "Como hacer feliz a un perro", new Answer[]{
                new Answer('A', "Ayuda a mantener un peso saludable, canaliza su energía y mejora su descanso. ", true),
                new Answer('B', "Solo es necesario para perros de razas grandes o de trabajo.", false),
                new Answer('C', "Debe sustituir por completo a cualquier juego mental.", false)
        });
        todasLasPreguntas[25] = new Question("¿Qué debes hacer respecto a la socialización de un perro?", "Como hacer feliz a un perro", new Answer[]{
                new Answer('A', "Mantenerlo aislado de otros perros hasta que cumpla tres años.", false),
                new Answer('B', "Exponerlo de forma positiva y controlada a personas, perros, sonidos y entornos variados. ", true),
                new Answer('C', "Obligarlo a interactuar con todos los perros del parque aunque muestre miedo", false)
        });
        todasLasPreguntas[26] = new Question("¿Cuál es la forma correcta de acariciar a un perro para que disfrute del contacto?", "Como hacer feliz a un perro", new Answer[]{
                new Answer('A', "Darle palmadas fuertes en la parte superior de la cabeza.", false),
                new Answer('B', "Acariciar suavemente zonas como el pecho, los hombros o la base de las orejas respetando su espacio.", true),
                new Answer('C', "Abrazarlo fuertemente por el cuello aunque intente apartarse.", false)
        });
        todasLasPreguntas[27] = new Question("¿Qué papel juega el descanso en la felicidad de un perro adulto?", "Como hacer feliz a un perro", new Answer[]{
                new Answer('A', "Necesitan dormir entre 12 y 14 horas al día en un lugar cómodo y tranquilo.", true),
                new Answer('B', "Solo necesitan dormir 4 o 5 horas por la noche.", false),
                new Answer('C', "Deben dormir siempre en el suelo frío para regular su temperatura.", false)
        });
        todasLasPreguntas[28] = new Question("¿Por qué es beneficioso enseñarle trucos nuevos mediante juegos a un perro?", "Como hacer feliz a un perro", new Answer[]{
                new Answer('A', "Porque fortalece el vínculo con su tutor y mantiene su mente activa.", true),
                new Answer('B', "Porque demuestra quién es el líder dominante de la manada.", false),
                new Answer('C', "Porque así deja de necesitar paseos en la calle.", false)
        });
        todasLasPreguntas[29] = new Question("¿Qué ocurre cuando un perro mastica mordedores naturales o juguetes adecuados?", "Como hacer feliz a un perro", new Answer[]{
                new Answer('A', "Aumenta su agresividad hacia los objetos de la casa.", false),
                new Answer('B', "Libera endorfinas que lo relajan y ayuda a mantener limpia su dentadura. ", true),
                new Answer('C', "Pierde el apetito por su comida principal.", false)
        });
        todasLasPreguntas[30] = new Question("¿Cómo debe ser la zona de descanso de un perro en el hogar?", "Como hacer feliz a un perro", new Answer[]{
                new Answer('A', "Situada en medio de un pasillo muy transitado para que vigile la casa.", false),
                new Answer('B', "Una cama cómoda y limpia ubicada en un rincón tranquilo libre de corrientes de aire.", true),
                new Answer('C', "Una caja sin acolchado cerca de la lavadora.", false)
        });
        todasLasPreguntas[31] = new Question("¿Qué actitud humana genera mayor bienestar emocional en un perro?", "Como hacer feliz a un perro", new Answer[]{
                new Answer('A', "La coherencia en las normas, la paciencia y la comunicación amable.", true),
                new Answer('B', "Cambiar las reglas según el estado de ánimo del dueño cada día.", false),
                new Answer('C', "Regañarlo horas después de que haya hecho una travesura.", false)
        });
        todasLasPreguntas[32] = new Question("¿Qué actividad deportiva o recreativa fomenta mucho el instinto natural del perro?", "Como hacer feliz a un perro", new Answer[]{
                new Answer('A', "Juegos de rastreo o búsqueda de premios escondidos por la casa. ", true),
                new Answer('B', "Dejarlo encerrado en una habitación oscura para que se calme.", false),
                new Answer('C', "Hacerlo correr sobre asfalto caliente al mediodía.", false)
        });
        todasLasPreguntas[33] = new Question("¿Qué importancia tiene la atención veterinaria preventiva para su felicidad?", "Como hacer feliz a un perro", new Answer[]{
                new Answer('A', "Ninguna, solo hay que acudir si el perro deja de caminar.", false),
                new Answer('B', "Es fundamental, ya que el dolor oculto o las molestias físicas causan malestar e irritabilidad. ", true),
                new Answer('C', "Solo es necesaria durante los primeros seis meses de vida.", false)
        });
        todasLasPreguntas[34] = new Question("Al jugar al \"tira y afloja\" con un perro, ¿qué regla ayuda a que el juego sea sano y divertido?", "Como hacer feliz a un perro", new Answer[]{
                new Answer('A', "Ganar siempre el humano para que el perro sepa quién manda.", false),
                new Answer('B', " Dejar que el perro gane a veces y enseñarle a soltar el juguete a cambio de otro premio. ", true),
                new Answer('C', "Tirar con brusquedad hacia arriba para levantar al perro del suelo.", false)
        });
        todasLasPreguntas[35] = new Question("¿Cómo afecta la calidad de la alimentación al estado de ánimo de un perro?", "Como hacer feliz a un perro", new Answer[]{
                new Answer('A', "Una dieta equilibrada y adaptada a su etapa vital mejora su energía, digestión y vitalidad. ", true),
                new Answer('B', "Cualquier comida humana con sal y condimentos los hace más felices.", false),
                new Answer('C', "Darles comida una sola vez cada dos días mejora su humor.", false)
        });
        todasLasPreguntas[36] = new Question("¿Qué debes hacer si tu perro muestra miedo ante un ruido fuerte, como petardos o tormentas?", "Como hacer feliz a un perro", new Answer[]{
                new Answer('A', "Dejarlo solo en el patio para que se enfrente a su miedo.", false),
                new Answer('B', "Acompañarlo con calma, ofrecerle un refugio seguro y no regañarlo por asustarse. ", true),
                new Answer('C', "Gritarle para que deje de temblar.", false)
        });
        todasLasPreguntas[37] = new Question("¿Por qué es recomendable variar de vez en cuando la ruta del paseo?", "Como hacer feliz a un perro", new Answer[]{
                new Answer('A', "Para evitar que el perro memorice el camino a casa.", false),
                new Answer('B', "Porque los olores y estímulos nuevos enriquecen su experiencia y evitan la monotonía.", true),
                new Answer('C', "Para cansarlo más rápido y volver antes a casa.", false)
        });
        todasLasPreguntas[38] = new Question("¿Qué significa cuando un perro te trae su juguete favorito?", "Como hacer feliz a un perro", new Answer[]{
                new Answer('A', "Que te está desafiando por el control de los recursos.", false),
                new Answer('B', "Que confía en ti y busca compartir un momento de juego o interacción social. ", true),
                new Answer('C', "Que quiere que le compres un juguete nuevo.", false)
        });
        todasLasPreguntas[39] = new Question("¿Cuál es la base principal de una relación feliz entre un perro y su familia?", "Como hacer feliz a un perro", new Answer[]{
                new Answer('A', "El miedo y la obediencia estricta sin margen de error.", false),
                new Answer('B', "La confianza mutua, el respeto a sus necesidades de especie y el afecto diario.", true),
                new Answer('C', "Comprarle ropa y accesorios costosos cada semana.", false)
        });

    }

    public Question[] obtenerPreguntasAleatorias(String categoria, int cantidad) {
        int contador = 0;

        for (Question pregunta : todasLasPreguntas) {
            if (pregunta != null && pregunta.getCategoria().equalsIgnoreCase(categoria)) {
                contador++;
            }
        }

        Question[] filtradas = new Question[contador];
        int indice = 0;
        for (Question pregunta : todasLasPreguntas) {
            if (pregunta != null && pregunta.getCategoria().equalsIgnoreCase(categoria)) {
                filtradas[indice++] = pregunta;
            }
        }

        Random aleatorio = new Random();
        for (int i = filtradas.length - 1; i > 0; i--) {
            int j = aleatorio.nextInt(i + 1);
            Question temporal = filtradas[i];
            filtradas[i] = filtradas[j];
            filtradas[j] = temporal;
        }

        int cantidadFinal = Math.min(cantidad, filtradas.length);
        Question[] resultado = new Question[cantidadFinal];
        for (int i = 0; i < cantidadFinal; i++) {
            resultado[i] = filtradas[i];
        }

        return resultado;
    }
}
