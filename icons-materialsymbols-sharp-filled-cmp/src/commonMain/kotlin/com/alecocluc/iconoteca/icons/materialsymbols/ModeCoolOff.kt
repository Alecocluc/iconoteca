package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ModeCoolOff: ImageVector
    get() {
        if (_ModeCoolOff != null) {
            return _ModeCoolOff!!
        }
        _ModeCoolOff = ImageVector.Builder(
            name = "ModeCoolOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(785f, 960f)
                lineTo(510f, 685f)
                lineTo(510f, 880f)
                lineTo(450f, 880f)
                lineTo(450f, 685f)
                lineTo(301f, 834f)
                lineTo(258f, 792f)
                lineTo(438f, 612f)
                lineTo(348f, 522f)
                lineTo(172f, 698f)
                lineTo(128f, 657f)
                lineTo(275f, 510f)
                lineTo(80f, 510f)
                lineTo(80f, 450f)
                lineTo(275f, 450f)
                lineTo(41f, 216f)
                lineTo(84f, 173f)
                lineTo(828f, 917f)
                lineTo(785f, 960f)
                close()
                moveTo(793f, 702f)
                lineTo(601f, 510f)
                lineTo(510f, 510f)
                lineTo(450f, 450f)
                lineTo(450f, 359f)
                lineTo(262f, 171f)
                lineTo(304f, 127f)
                lineTo(450f, 274f)
                lineTo(450f, 80f)
                lineTo(510f, 80f)
                lineTo(510f, 274f)
                lineTo(660f, 124f)
                lineTo(702f, 167f)
                lineTo(510f, 359f)
                lineTo(510f, 450f)
                lineTo(601f, 450f)
                lineTo(790f, 261f)
                lineTo(833f, 303f)
                lineTo(686f, 450f)
                lineTo(880f, 450f)
                lineTo(880f, 510f)
                lineTo(686f, 510f)
                lineTo(834f, 659f)
                lineTo(793f, 702f)
                close()
            }
        }.build()
        return _ModeCoolOff!!
    }

@Suppress("ObjectPropertyName")
private var _ModeCoolOff: ImageVector? = null
