package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DesktopOff20: ImageVector
    get() {
        if (_DesktopOff20 != null) {
            return _DesktopOff20!!
        }
        _DesktopOff20 = ImageVector.Builder(
            name = "DesktopOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(14.3f, 15f)
                lineToRelative(2.85f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                curveToRelative(-0.1f, 0.2f, -0.15f, 0.42f, -0.15f, 0.65f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(7f)
                verticalLineToRelative(2f)
                horizontalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(13f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(1.3f)
                close()
                moveToRelative(3.7f, -1.5f)
                curveToRelative(0f, 0.64f, -0.4f, 1.2f, -0.97f, 1.4f)
                lineTo(4.13f, 2f)
                horizontalLineTo(16.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(10f)
                close()
                moveTo(12f, 15f)
                verticalLineToRelative(2f)
                horizontalLineTo(8f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(4f)
                close()
            }
        }.build()
        return _DesktopOff20!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopOff20: ImageVector? = null
