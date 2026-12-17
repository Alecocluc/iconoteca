package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DesktopMac16: ImageVector
    get() {
        if (_DesktopMac16 != null) {
            return _DesktopMac16!!
        }
        _DesktopMac16 = ImageVector.Builder(
            name = "DesktopMac16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.01f, 3.8f)
                lineTo(2f, 4f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(12f)
                horizontalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -1.99f, 1.8f)
                close()
                moveTo(9f, 12f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.18f, 0.03f, 0.34f, 0.09f, 0.5f)
                horizontalLineTo(6.9f)
                curveToRelative(0.06f, -0.16f, 0.09f, -0.32f, 0.09f, -0.5f)
                verticalLineTo(12f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(3f, -1f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                close()
            }
        }.build()
        return _DesktopMac16!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopMac16: ImageVector? = null
