package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Knife: ImageVector
    get() {
        if (_Knife != null) {
            return _Knife!!
        }
        _Knife = ImageVector.Builder(
            name = "Knife",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(234.64f, 29.37f)
                arcToRelative(32f, 32f, 0f, false, false, -45.26f, 0f)
                lineToRelative(-0.1f, 0.1f)
                lineTo(15.41f, 207.79f)
                arcToRelative(12f, 12f, 0f, false, false, 5.89f, 20.1f)
                arcTo(159.13f, 159.13f, 0f, false, false, 57.19f, 232f)
                curveToRelative(34.21f, 0f, 68.42f, -11.11f, 100.55f, -32.9f)
                curveToRelative(32.29f, -21.9f, 51.09f, -46.74f, 51.87f, -47.78f)
                arcToRelative(12f, 12f, 0f, false, false, -1.11f, -15.7f)
                lineToRelative(-16f, -16f)
                lineToRelative(42.29f, -45.08f)
                arcTo(32.09f, 32.09f, 0f, false, false, 234.64f, 29.37f)
                close()
                moveToRelative(-91f, 150.25f)
                curveTo(112.74f, 200.43f, 81f, 209.85f, 49f, 207.77f)
                lineTo(146.6f, 107.64f)
                lineToRelative(37.13f, 37.16f)
                arcTo(222.39f, 222.39f, 0f, false, true, 143.67f, 179.62f)
                close()
                moveToRelative(74f, -121.94f)
                lineToRelative(-0.26f, 0.27f)
                lineToRelative(-41.89f, 44.66f)
                lineTo(163.37f, 90.44f)
                lineToRelative(43f, -44.12f)
                arcToRelative(8f, 8f, 0f, false, true, 11.28f, 11.36f)
                close()
            }
        }.build()
        return _Knife!!
    }

@Suppress("ObjectPropertyName")
private var _Knife: ImageVector? = null
