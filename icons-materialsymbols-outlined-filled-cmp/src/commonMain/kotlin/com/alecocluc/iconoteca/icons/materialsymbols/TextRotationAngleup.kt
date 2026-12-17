package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TextRotationAngleup: ImageVector
    get() {
        if (_TextRotationAngleup != null) {
            return _TextRotationAngleup!!
        }
        _TextRotationAngleup = ImageVector.Builder(
            name = "TextRotationAngleup",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(375f, 868f)
                lineTo(333f, 826f)
                lineTo(739f, 420f)
                lineTo(661f, 420f)
                lineTo(661f, 360f)
                lineTo(841f, 360f)
                lineTo(841f, 540f)
                lineTo(781f, 540f)
                lineTo(781f, 462f)
                lineTo(375f, 868f)
                close()
                moveTo(329f, 629f)
                lineTo(135f, 200f)
                lineTo(175f, 160f)
                lineTo(604f, 355f)
                lineTo(564f, 394f)
                lineTo(450f, 340f)
                lineTo(314f, 474f)
                lineTo(368f, 589f)
                lineTo(329f, 629f)
                close()
                moveTo(292f, 430f)
                lineTo(406f, 318f)
                lineTo(196f, 219f)
                lineTo(193f, 221f)
                lineTo(292f, 430f)
                close()
            }
        }.build()
        return _TextRotationAngleup!!
    }

@Suppress("ObjectPropertyName")
private var _TextRotationAngleup: ImageVector? = null
