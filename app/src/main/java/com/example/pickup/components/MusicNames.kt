package com.example.pickup.components

// Reference: GenAi see prompt(s) (11) in report (AI_LOG.txt)

import android.content.res.Resources
import com.example.pickup.R

// Tuning, scale, note and chord names are stored in English in the database
// (SeedData). These helpers swap them for the phone's language when they are
// shown, using string resources, so res/values-es translates them like any
// other text. Not covered in the labs.
// Reference: https://developer.android.com/guide/topics/resources/localization

private const val LETTERS = "CDEFGAB"

// Only the letter changes; sharps, flats and "m" (minor) stay.
// In Spanish: "E" -> "Mi", "Bb" -> "Sib", "Em" -> "Mim"
fun Resources.noteLabel(note: String): String {
    val index = LETTERS.indexOf(note.firstOrNull() ?: return note)
    if (index < 0) return note
    return getStringArray(R.array.note_letters)[index] + note.drop(1)
}

// "E minor pentatonic" -> root "E" + type "minor pentatonic"
fun Resources.scaleLabel(scale: String): String {
    val root = scale.substringBefore(" ")
    val format = when (scale.substringAfter(" ")) {
        "major" -> R.string.scale_major
        "major pentatonic" -> R.string.scale_major_pentatonic
        "minor pentatonic" -> R.string.scale_minor_pentatonic
        "mixolydian" -> R.string.scale_mixolydian
        else -> return scale // unknown type: show it as stored
    }
    return getString(format, noteLabel(root))
}

fun Resources.tuningLabel(name: String): String {
    val label = when (name) {
        "Standard" -> R.string.tuning_standard
        "Drop D" -> R.string.tuning_drop_d
        "DADGAD" -> R.string.tuning_dadgad
        "Open G" -> R.string.tuning_open_g
        "Open D" -> R.string.tuning_open_d
        "Half Step Down" -> R.string.tuning_half_step_down
        "Double Drop D" -> R.string.tuning_double_drop_d
        else -> return name
    }
    return getString(label)
}
