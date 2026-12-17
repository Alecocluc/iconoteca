package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DesktopEdit16: ImageVector
    get() {
        if (_DesktopEdit16 != null) {
            return _DesktopEdit16!!
        }
        _DesktopEdit16 = ImageVector.Builder(
            name = "DesktopEdit16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(6.98f, 6.38f)
                lineToRelative(4.83f, -4.83f)
                arcToRelative(1.87f, 1.87f, 0f, true, true, 2.64f, 2.64f)
                lineTo(9.62f, 9.02f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -1.02f, 0.58f)
                lineToRelative(-1.5f, 0.37f)
                arcTo(0.89f, 0.89f, 0f, false, true, 6.04f, 8.9f)
                lineToRelative(0.37f, -1.5f)
                curveToRelative(0.1f, -0.39f, 0.3f, -0.74f, 0.58f, -1.02f)
                close()
                moveToRelative(-0.7f, -0.71f)
                lineTo(9.93f, 2f)
                horizontalLineTo(3.5f)
                curveTo(2.67f, 2f, 2f, 2.67f, 2f, 3.5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(6f)
                verticalLineToRelative(1f)
                horizontalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineTo(10f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(6.06f)
                lineToRelative(-3.67f, 3.67f)
                curveToRelative(-0.4f, 0.4f, -0.92f, 0.7f, -1.48f, 0.84f)
                lineToRelative(-1.5f, 0.37f)
                arcToRelative(1.89f, 1.89f, 0f, false, true, -2.3f, -2.29f)
                lineToRelative(0.38f, -1.5f)
                arcToRelative(3.2f, 3.2f, 0f, false, true, 0.84f, -1.48f)
                close()
                moveTo(9f, 12f)
                verticalLineToRelative(1f)
                horizontalLineTo(7f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(2f)
                close()
            }
        }.build()
        return _DesktopEdit16!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopEdit16: ImageVector? = null
