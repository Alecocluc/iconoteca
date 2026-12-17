package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Egg: ImageVector
    get() {
        if (_Egg != null) {
            return _Egg!!
        }
        _Egg = ImageVector.Builder(
            name = "Egg",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 20f)
                curveTo(92.87f, 20f, 44f, 86.52f, 44f, 152f)
                arcToRelative(84f, 84f, 0f, false, false, 168f, 0f)
                curveTo(212f, 86.52f, 163.13f, 20f, 128f, 20f)
                close()
                moveToRelative(0f, 208f)
                arcToRelative(76.08f, 76.08f, 0f, false, true, -76f, -76f)
                curveToRelative(0f, -28.46f, 10f, -59.73f, 27.33f, -85.78f)
                curveTo(94.81f, 43f, 113.91f, 28f, 128f, 28f)
                reflectiveCurveToRelative(33.19f, 15f, 48.67f, 38.22f)
                curveTo(194f, 92.27f, 204f, 123.54f, 204f, 152f)
                arcTo(76.08f, 76.08f, 0f, false, true, 128f, 228f)
                close()
            }
        }.build()
        return _Egg!!
    }

@Suppress("ObjectPropertyName")
private var _Egg: ImageVector? = null
