package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ModeCool: ImageVector
    get() {
        if (_ModeCool != null) {
            return _ModeCool!!
        }
        _ModeCool = ImageVector.Builder(
            name = "ModeCool",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 880f)
                lineTo(450f, 685f)
                lineTo(301f, 834f)
                lineTo(258f, 792f)
                lineTo(450f, 600f)
                lineTo(450f, 510f)
                lineTo(360f, 510f)
                lineTo(172f, 698f)
                lineTo(128f, 657f)
                lineTo(275f, 510f)
                lineTo(80f, 510f)
                lineTo(80f, 450f)
                lineTo(275f, 450f)
                lineTo(125f, 300f)
                lineTo(168f, 257f)
                lineTo(360f, 450f)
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
                lineTo(601f, 510f)
                lineTo(510f, 510f)
                lineTo(510f, 600f)
                lineTo(702f, 793f)
                lineTo(661f, 836f)
                lineTo(510f, 685f)
                lineTo(510f, 880f)
                lineTo(450f, 880f)
                close()
            }
        }.build()
        return _ModeCool!!
    }

@Suppress("ObjectPropertyName")
private var _ModeCool: ImageVector? = null
