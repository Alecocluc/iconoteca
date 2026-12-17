package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GameControllerButtonA20: ImageVector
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
                moveToRelative(0f, 1f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, 14f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, -14f)
                close()
                moveToRelative(0f, 2.5f)
                curveToRelative(0.2f, 0f, 0.39f, 0.12f, 0.46f, 0.31f)
                lineToRelative(3f, 7.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.92f, 0.38f)
                lineToRelative(-0.88f, -2.2f)
                lineToRelative(-0.02f, 0.01f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.15f, -0.03f)
                lineToRelative(-0.89f, 2.22f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.92f, -0.38f)
                lineToRelative(3f, -7.5f)
                lineToRelative(0.03f, -0.06f)
                arcTo(0.5f, 0.5f, 0f, false, true, 10f, 5.5f)
                close()
                moveToRelative(-1.26f, 5f)
                horizontalLineToRelative(2.52f)
                lineTo(10f, 7.34f)
                lineTo(8.74f, 10.5f)
                close()
            }
        }.build()
        return _GameControllerButtonA20!!
    }

@Suppress("ObjectPropertyName")
private var _GameControllerButtonA20: ImageVector? = null
