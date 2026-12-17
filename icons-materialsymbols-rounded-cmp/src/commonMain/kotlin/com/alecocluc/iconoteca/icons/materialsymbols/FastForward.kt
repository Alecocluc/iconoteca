package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FastForward: ImageVector
    get() {
        if (_FastForward != null) {
            return _FastForward!!
        }
        _FastForward = ImageVector.Builder(
            name = "FastForward",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(104f, 663f)
                lineTo(104f, 297f)
                quadTo(104f, 283f, 113f, 275f)
                quadTo(122f, 267f, 134f, 267f)
                quadTo(139f, 267f, 143f, 268.5f)
                quadTo(147f, 270f, 151f, 273f)
                lineTo(414f, 455f)
                quadTo(421f, 460f, 424f, 466.5f)
                quadTo(427f, 473f, 427f, 480f)
                quadTo(427f, 487f, 424f, 493.5f)
                quadTo(421f, 500f, 414f, 505f)
                lineTo(151f, 687f)
                quadTo(147f, 690f, 143f, 691.5f)
                quadTo(139f, 693f, 134f, 693f)
                quadTo(122f, 693f, 113f, 685f)
                quadTo(104f, 677f, 104f, 663f)
                close()
                moveTo(511f, 663f)
                lineTo(511f, 297f)
                quadTo(511f, 283f, 520f, 275f)
                quadTo(529f, 267f, 541f, 267f)
                quadTo(546f, 267f, 550f, 268.5f)
                quadTo(554f, 270f, 558f, 273f)
                lineTo(821f, 455f)
                quadTo(828f, 460f, 831f, 466.5f)
                quadTo(834f, 473f, 834f, 480f)
                quadTo(834f, 487f, 831f, 493.5f)
                quadTo(828f, 500f, 821f, 505f)
                lineTo(558f, 687f)
                quadTo(554f, 690f, 550f, 691.5f)
                quadTo(546f, 693f, 541f, 693f)
                quadTo(529f, 693f, 520f, 685f)
                quadTo(511f, 677f, 511f, 663f)
                close()
                moveTo(164f, 480f)
                close()
                moveTo(571f, 480f)
                close()
                moveTo(164f, 605f)
                lineTo(345f, 480f)
                lineTo(164f, 355f)
                lineTo(164f, 605f)
                close()
                moveTo(571f, 605f)
                lineTo(752f, 480f)
                lineTo(571f, 355f)
                lineTo(571f, 605f)
                close()
            }
        }.build()
        return _FastForward!!
    }

@Suppress("ObjectPropertyName")
private var _FastForward: ImageVector? = null
