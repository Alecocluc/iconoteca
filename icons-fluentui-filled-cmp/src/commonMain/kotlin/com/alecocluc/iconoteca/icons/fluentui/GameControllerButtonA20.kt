package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GameControllerButtonA20: ImageVector
    get() {
        if (_GameControllerButtonA20 != null) {
            return _GameControllerButtonA20!!
        }
        _GameControllerButtonA20 = ImageVector.Builder(
            name = "GameControllerButtonA20",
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
                moveToRelative(0f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.43f, 0.25f)
                lineToRelative(-0.03f, 0.06f)
                lineToRelative(-3f, 7.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.92f, 0.38f)
                lineToRelative(0.89f, -2.22f)
                lineToRelative(0.15f, 0.03f)
                horizontalLineToRelative(3.16f)
                lineToRelative(0.88f, 2.19f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.92f, -0.38f)
                lineToRelative(-3f, -7.5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 10f, 5.5f)
                close()
                moveToRelative(1.26f, 5f)
                horizontalLineTo(8.74f)
                lineTo(10f, 7.34f)
                lineToRelative(1.26f, 3.16f)
                close()
            }
        }.build()
        return _GameControllerButtonA20!!
    }

@Suppress("ObjectPropertyName")
private var _GameControllerButtonA20: ImageVector? = null
