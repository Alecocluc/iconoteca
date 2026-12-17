package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Smiley: ImageVector
    get() {
        if (_Smiley != null) {
            return _Smiley!!
        }
        _Smiley = ImageVector.Builder(
            name = "Smiley",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(178.39f, 158f)
                curveToRelative(-11f, 19.06f, -29.39f, 30f, -50.39f, 30f)
                reflectiveCurveToRelative(-39.36f, -10.93f, -50.39f, -30f)
                arcToRelative(12f, 12f, 0f, false, true, 20.78f, -12f)
                curveToRelative(3.89f, 6.73f, 12.91f, 18f, 29.61f, 18f)
                reflectiveCurveToRelative(25.72f, -11.28f, 29.61f, -18f)
                arcToRelative(12f, 12f, 0f, true, true, 20.78f, 12f)
                close()
                moveTo(236f, 128f)
                arcTo(108f, 108f, 0f, true, true, 128f, 20f)
                arcTo(108.12f, 108.12f, 0f, false, true, 236f, 128f)
                close()
                moveToRelative(-24f, 0f)
                arcToRelative(84f, 84f, 0f, true, false, -84f, 84f)
                arcTo(84.09f, 84.09f, 0f, false, false, 212f, 128f)
                close()
                moveTo(92f, 124f)
                arcToRelative(16f, 16f, 0f, true, false, -16f, -16f)
                arcTo(16f, 16f, 0f, false, false, 92f, 124f)
                close()
                moveToRelative(72f, -32f)
                arcToRelative(16f, 16f, 0f, true, false, 16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 164f, 92f)
                close()
            }
        }.build()
        return _Smiley!!
    }

@Suppress("ObjectPropertyName")
private var _Smiley: ImageVector? = null
