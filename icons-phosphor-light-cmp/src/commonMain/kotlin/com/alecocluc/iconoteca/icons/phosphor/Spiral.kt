package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Spiral: ImageVector
    get() {
        if (_Spiral != null) {
            return _Spiral!!
        }
        _Spiral = ImageVector.Builder(
            name = "Spiral",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(246f, 144f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                arcToRelative(98.11f, 98.11f, 0f, false, false, -98f, -98f)
                arcToRelative(90.1f, 90.1f, 0f, false, false, -90f, 90f)
                arcToRelative(82.1f, 82.1f, 0f, false, false, 82f, 82f)
                arcToRelative(74.09f, 74.09f, 0f, false, false, 74f, -74f)
                arcToRelative(66.08f, 66.08f, 0f, false, false, -66f, -66f)
                arcToRelative(58.07f, 58.07f, 0f, false, false, -58f, 58f)
                arcToRelative(50.06f, 50.06f, 0f, false, false, 50f, 50f)
                arcToRelative(42f, 42f, 0f, false, false, 42f, -42f)
                arcToRelative(34f, 34f, 0f, false, false, -34f, -34f)
                arcToRelative(26f, 26f, 0f, false, false, -26f, 26f)
                arcToRelative(18f, 18f, 0f, false, false, 18f, 18f)
                arcToRelative(10f, 10f, 0f, false, false, 10f, -10f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                arcToRelative(14f, 14f, 0f, false, true, 14f, 14f)
                arcToRelative(22f, 22f, 0f, false, true, -22f, 22f)
                arcToRelative(30f, 30f, 0f, false, true, -30f, -30f)
                arcToRelative(38f, 38f, 0f, false, true, 38f, -38f)
                arcToRelative(46.06f, 46.06f, 0f, false, true, 46f, 46f)
                arcToRelative(54.06f, 54.06f, 0f, false, true, -54f, 54f)
                arcToRelative(62.07f, 62.07f, 0f, false, true, -62f, -62f)
                arcToRelative(70.08f, 70.08f, 0f, false, true, 70f, -70f)
                arcToRelative(78.09f, 78.09f, 0f, false, true, 78f, 78f)
                arcToRelative(86.1f, 86.1f, 0f, false, true, -86f, 86f)
                arcToRelative(94.11f, 94.11f, 0f, false, true, -94f, -94f)
                arcTo(102.12f, 102.12f, 0f, false, true, 136f, 34f)
                arcTo(110.13f, 110.13f, 0f, false, true, 246f, 144f)
                close()
            }
        }.build()
        return _Spiral!!
    }

@Suppress("ObjectPropertyName")
private var _Spiral: ImageVector? = null
