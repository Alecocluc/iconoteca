package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.KeyOff: ImageVector
    get() {
        if (_KeyOff != null) {
            return _KeyOff!!
        }
        _KeyOff = ImageVector.Builder(
            name = "KeyOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12.83f, 10f)
                lineToRelative(4.09f, 4.09f)
                lineTo(17f, 14f)
                lineToRelative(1.29f, 1.29f)
                curveToRelative(0.39f, 0.39f, 1.03f, 0.39f, 1.42f, 0f)
                lineToRelative(2.59f, -2.61f)
                arcToRelative(0.999f, 0.999f, 0f, false, false, -0.01f, -1.42f)
                lineToRelative(-0.99f, -0.97f)
                curveToRelative(-0.2f, -0.19f, -0.45f, -0.29f, -0.71f, -0.29f)
                horizontalLineToRelative(-7.76f)
                close()
                moveToRelative(6.24f, 11.9f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(3.51f, 3.51f)
                arcTo(0.996f, 0.996f, 0f, true, false, 2.1f, 4.92f)
                lineTo(3.98f, 6.8f)
                arcTo(6.041f, 6.041f, 0f, false, false, 1f, 12f)
                curveToRelative(0f, 3.31f, 2.69f, 6f, 6f, 6f)
                curveToRelative(2.21f, 0f, 4.15f, -1.2f, 5.18f, -2.99f)
                lineToRelative(6.89f, 6.89f)
                close()
                moveToRelative(-9.16f, -9.16f)
                arcTo(3.015f, 3.015f, 0f, false, true, 7f, 15f)
                curveToRelative(-1.65f, 0f, -3f, -1.35f, -3f, -3f)
                curveToRelative(0f, -1.4f, 0.97f, -2.58f, 2.26f, -2.91f)
                lineToRelative(3.65f, 3.65f)
                close()
            }
        }.build()
        return _KeyOff!!
    }

@Suppress("ObjectPropertyName")
private var _KeyOff: ImageVector? = null
