package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SmileySticker: ImageVector
    get() {
        if (_SmileySticker != null) {
            return _SmileySticker!!
        }
        _SmileySticker = ImageVector.Builder(
            name = "SmileySticker",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 26f)
                arcToRelative(102f, 102f, 0f, true, false, 30f, 199.52f)
                arcToRelative(6f, 6f, 0f, false, false, 2.48f, -1.49f)
                lineTo(224f, 160.46f)
                arcToRelative(6f, 6f, 0f, false, false, 1.49f, -2.49f)
                arcTo(102.06f, 102.06f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(86.47f, 127f)
                lineToRelative(-61.42f, 61.43f)
                arcTo(89.91f, 89.91f, 0f, true, true, 214.47f, 153f)
                close()
                moveTo(82f, 108f)
                arcToRelative(10f, 10f, 0f, true, true, 10f, 10f)
                arcTo(10f, 10f, 0f, false, true, 82f, 108f)
                close()
                moveToRelative(92f, 0f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 174f, 108f)
                close()
                moveToRelative(-0.81f, 47f)
                curveToRelative(-9.92f, 17.16f, -26.39f, 27f, -45.19f, 27f)
                reflectiveCurveToRelative(-35.27f, -9.84f, -45.19f, -27f)
                arcToRelative(6f, 6f, 0f, false, true, 10.38f, -6f)
                curveToRelative(7.84f, 13.54f, 20.2f, 21f, 34.81f, 21f)
                reflectiveCurveToRelative(27f, -7.46f, 34.81f, -21f)
                arcToRelative(6f, 6f, 0f, true, true, 10.38f, 6f)
                close()
            }
        }.build()
        return _SmileySticker!!
    }

@Suppress("ObjectPropertyName")
private var _SmileySticker: ImageVector? = null
