package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallForward20: ImageVector
    get() {
        if (_CallForward20 != null) {
            return _CallForward20!!
        }
        _CallForward20 = ImageVector.Builder(
            name = "CallForward20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9.29f, 2.2f)
                lineToRelative(-0.85f, -0.16f)
                arcToRelative(2.53f, 2.53f, 0f, false, false, -2.32f, 0.81f)
                curveTo(4.7f, 4.42f, 4f, 6.87f, 4f, 10.2f)
                curveToRelative(0f, 3.32f, 0.72f, 5.7f, 2.13f, 7.12f)
                curveToRelative(0.6f, 0.6f, 1.5f, 0.83f, 2.34f, 0.58f)
                lineToRelative(0.84f, -0.25f)
                curveToRelative(0.8f, -0.23f, 1.33f, -1f, 1.24f, -1.82f)
                lineToRelative(-0.17f, -1.63f)
                arcToRelative(1.53f, 1.53f, 0f, false, false, -1.26f, -1.36f)
                lineToRelative(-1.8f, -0.32f)
                arcToRelative(6.36f, 6.36f, 0f, false, true, -0.16f, -4.98f)
                lineToRelative(1.93f, -0.5f)
                curveToRelative(0.7f, -0.19f, 1.21f, -0.8f, 1.28f, -1.5f)
                lineToRelative(0.17f, -1.65f)
                arcToRelative(1.54f, 1.54f, 0f, false, false, -1.25f, -1.7f)
                close()
                moveToRelative(5.06f, 3.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(16.29f, 9f)
                horizontalLineTo(10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5.8f)
                lineToRelative(-2.65f, 2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(3.5f, -3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-3.5f, -3.5f)
                close()
            }
        }.build()
        return _CallForward20!!
    }

@Suppress("ObjectPropertyName")
private var _CallForward20: ImageVector? = null
