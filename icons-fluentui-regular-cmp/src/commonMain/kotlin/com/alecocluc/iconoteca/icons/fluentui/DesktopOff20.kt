package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DesktopOff20: ImageVector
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
                moveToRelative(2.28f, 2.98f)
                lineToRelative(-0.13f, -0.13f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(14.29f, 15f)
                horizontalLineTo(13f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(7f)
                verticalLineToRelative(-2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, 0.28f, -1.02f)
                close()
                moveTo(13.29f, 14f)
                lineTo(3.03f, 3.74f)
                arcTo(1f, 1f, 0f, false, false, 3f, 4f)
                verticalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(9.3f)
                close()
                moveTo(17f, 13f)
                arcToRelative(1f, 1f, 0f, false, true, -0.89f, 1f)
                lineToRelative(0.8f, 0.78f)
                arcTo(2f, 2f, 0f, false, false, 18f, 13f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4.12f)
                lineToRelative(1f, 1f)
                horizontalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(9f)
                close()
                moveToRelative(-5f, 2f)
                horizontalLineTo(8f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-2f)
                close()
            }
        }.build()
        return _DesktopOff20!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopOff20: ImageVector? = null
