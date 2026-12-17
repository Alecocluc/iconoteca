package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.KeyOff: ImageVector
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
                moveTo(16.91f, 14.09f)
                lineTo(17f, 14f)
                lineToRelative(2f, 2f)
                lineToRelative(4f, -4.04f)
                lineTo(21f, 10f)
                horizontalLineToRelative(-8.17f)
                lineToRelative(4.08f, 4.09f)
                close()
                moveTo(3.98f, 6.81f)
                arcTo(6.012f, 6.012f, 0f, false, false, 1f, 12f)
                curveToRelative(0f, 3.31f, 2.69f, 6f, 6f, 6f)
                curveToRelative(2.21f, 0f, 4.15f, -1.2f, 5.18f, -2.99f)
                lineToRelative(7.59f, 7.59f)
                lineToRelative(1.41f, -1.41f)
                lineTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineToRelative(2.59f, 2.59f)
                close()
                moveToRelative(5.93f, 5.93f)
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
