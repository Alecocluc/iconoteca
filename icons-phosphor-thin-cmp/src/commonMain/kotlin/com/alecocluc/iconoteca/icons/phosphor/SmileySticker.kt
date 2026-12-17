package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SmileySticker: ImageVector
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
                moveTo(128f, 28f)
                arcToRelative(100f, 100f, 0f, true, false, 29.39f, 195.61f)
                arcToRelative(3.94f, 3.94f, 0f, false, false, 1.66f, -1f)
                lineTo(222.62f, 159f)
                arcToRelative(4f, 4f, 0f, false, false, 1f, -1.65f)
                arcTo(100.07f, 100.07f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(88.25f, 126.1f)
                lineTo(154.1f, 216.25f)
                arcToRelative(91.88f, 91.88f, 0f, true, true, 62.15f, -62.15f)
                close()
                moveTo(84f, 108f)
                arcToRelative(8f, 8f, 0f, true, true, 8f, 8f)
                arcTo(8f, 8f, 0f, false, true, 84f, 108f)
                close()
                moveToRelative(88f, 0f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 172f, 108f)
                close()
                moveToRelative(-0.54f, 46f)
                curveToRelative(-9.55f, 16.52f, -25.39f, 26f, -43.46f, 26f)
                reflectiveCurveToRelative(-33.91f, -9.48f, -43.46f, -26f)
                arcToRelative(4f, 4f, 0f, false, true, 6.92f, -4f)
                curveToRelative(8.21f, 14.19f, 21.19f, 22f, 36.54f, 22f)
                reflectiveCurveToRelative(28.33f, -7.81f, 36.54f, -22f)
                arcToRelative(4f, 4f, 0f, true, true, 6.92f, 4f)
                close()
            }
        }.build()
        return _SmileySticker!!
    }

@Suppress("ObjectPropertyName")
private var _SmileySticker: ImageVector? = null
