package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.EggCrack: ImageVector
    get() {
        if (_EggCrack != null) {
            return _EggCrack!!
        }
        _EggCrack = ImageVector.Builder(
            name = "EggCrack",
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
                curveToRelative(11.39f, 0f, 26.05f, 9.8f, 39.42f, 25.82f)
                lineTo(125f, 101.34f)
                arcToRelative(4f, 4f, 0f, false, false, 2f, 6.54f)
                lineToRelative(28.3f, 7.08f)
                lineToRelative(-7.25f, 36.26f)
                arcToRelative(4f, 4f, 0f, false, false, 3.14f, 4.7f)
                arcToRelative(3.44f, 3.44f, 0f, false, false, 0.78f, 0.08f)
                arcToRelative(4f, 4f, 0f, false, false, 3.92f, -3.22f)
                lineToRelative(8f, -40f)
                arcToRelative(4f, 4f, 0f, false, false, -2.95f, -4.66f)
                lineToRelative(-25.58f, -6.4f)
                lineTo(172.44f, 60.2f)
                quadToRelative(2.16f, 2.91f, 4.23f, 6f)
                curveTo(194f, 92.27f, 204f, 123.54f, 204f, 152f)
                arcTo(76.08f, 76.08f, 0f, false, true, 128f, 228f)
                close()
            }
        }.build()
        return _EggCrack!!
    }

@Suppress("ObjectPropertyName")
private var _EggCrack: ImageVector? = null
