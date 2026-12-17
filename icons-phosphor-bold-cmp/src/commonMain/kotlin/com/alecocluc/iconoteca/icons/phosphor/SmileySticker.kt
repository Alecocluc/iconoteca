package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SmileySticker: ImageVector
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
                moveTo(128f, 20f)
                arcToRelative(108f, 108f, 0f, true, false, 31.74f, 211.26f)
                arcToRelative(12f, 12f, 0f, false, false, 5f, -3f)
                lineToRelative(63.57f, -63.57f)
                arcToRelative(12.05f, 12.05f, 0f, false, false, 3f, -5f)
                arcTo(108.08f, 108.08f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(81.12f, 129.91f)
                lineToRelative(-59.2f, 59.2f)
                arcToRelative(83.87f, 83.87f, 0f, true, true, 59.2f, -59.2f)
                close()
                moveTo(76f, 108f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 76f, 108f)
                close()
                moveToRelative(104f, 0f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 180f, 108f)
                close()
                moveToRelative(-1.61f, 50f)
                curveToRelative(-11f, 19.06f, -29.39f, 30f, -50.39f, 30f)
                reflectiveCurveToRelative(-39.36f, -10.93f, -50.39f, -30f)
                arcToRelative(12f, 12f, 0f, false, true, 20.78f, -12f)
                curveToRelative(3.89f, 6.73f, 12.91f, 18f, 29.61f, 18f)
                reflectiveCurveToRelative(25.72f, -11.28f, 29.61f, -18f)
                arcToRelative(12f, 12f, 0f, true, true, 20.78f, 12f)
                close()
            }
        }.build()
        return _SmileySticker!!
    }

@Suppress("ObjectPropertyName")
private var _SmileySticker: ImageVector? = null
