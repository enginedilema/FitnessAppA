package org.insbaixcamp.appfitnessa.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import org.insbaixcamp.appfitnessa.model.Exercise

@Composable
fun ExerciseItem(exercise: Exercise) {
    Card(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp)){
        Row(){
            AsyncImage(model = exercise.gifUrl,
                contentDescription = exercise.name)
            //Imatge
            Column(){
                Text(exercise.name)
                Text(exercise.bodyParts.joinToString())
            }
            }
        }
    }


@Preview
@Composable
fun ExerciseItemPreview() {
    val exercise = Exercise(
        exerciseId = "1",
        name = "Pull-ups", gifUrl = "https://lorem.com/400/400",
        bodyParts = TODO(),
        equipments = TODO(),
        targetMuscles = TODO(),
        instructions = TODO()
    )
    ExerciseItem(exercise)
}
