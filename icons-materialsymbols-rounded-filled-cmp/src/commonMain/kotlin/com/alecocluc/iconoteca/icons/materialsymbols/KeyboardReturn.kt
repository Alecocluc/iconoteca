package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.KeyboardReturn: ImageVector
    get() {
        if (_KeyboardReturn != null) {
            return _KeyboardReturn!!
        }
        _KeyboardReturn = ImageVector.Builder(
            name = "KeyboardReturn",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 511f)
                lineTo(381f, 656f)
                quadTo(390f, 665f, 389.5f, 677f)
                quadTo(389f, 689f, 380f, 698f)
                quadTo(371f, 707f, 358.5f, 707f)
                quadTo(346f, 707f, 337f, 698f)
                lineTo(141f, 502f)
                quadTo(136f, 497f, 134f, 492f)
                quadTo(132f, 487f, 132f, 481f)
                quadTo(132f, 475f, 134f, 470f)
                quadTo(136f, 465f, 141f, 460f)
                lineTo(338f, 263f)
                quadTo(347f, 254f, 359.5f, 254f)
                quadTo(372f, 254f, 381f, 263f)
                quadTo(390f, 272f, 390f, 284.5f)
                quadTo(390f, 297f, 381f, 306f)
                lineTo(235f, 452f)
                lineTo(780f, 452f)
                lineTo(780f, 310f)
                quadTo(780f, 297f, 788.5f, 288.5f)
                quadTo(797f, 280f, 810f, 280f)
                quadTo(823f, 280f, 831.5f, 288.5f)
                quadTo(840f, 297f, 840f, 310f)
                lineTo(840f, 451f)
                quadTo(840f, 476f, 822.5f, 493.5f)
                quadTo(805f, 511f, 780f, 511f)
                lineTo(236f, 511f)
                close()
            }
        }.build()
        return _KeyboardReturn!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardReturn: ImageVector? = null
