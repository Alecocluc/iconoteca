package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GameControllerButtonX20: ImageVector
    get() {
        if (_GameControllerButtonX20 != null) {
            return _GameControllerButtonX20!!
        }
        _GameControllerButtonX20 = ImageVector.Builder(
            name = "GameControllerButtonX20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, true, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, 14f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, -14f)
                close()
                moveToRelative(2.65f, 3.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineTo(10.71f, 10f)
                lineToRelative(2.64f, 2.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineTo(10f, 10.71f)
                lineToRelative(-2.65f, 2.64f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineTo(9.29f, 10f)
                lineTo(6.65f, 7.35f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineTo(10f, 9.29f)
                lineToRelative(2.65f, -2.64f)
                close()
            }
        }.build()
        return _GameControllerButtonX20!!
    }

@Suppress("ObjectPropertyName")
private var _GameControllerButtonX20: ImageVector? = null
