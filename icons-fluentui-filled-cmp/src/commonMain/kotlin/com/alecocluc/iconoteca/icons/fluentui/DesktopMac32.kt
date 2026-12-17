package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DesktopMac32: ImageVector
    get() {
        if (_DesktopMac32 != null) {
            return _DesktopMac32!!
        }
        _DesktopMac32 = ImageVector.Builder(
            name = "DesktopMac32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.02f, 7.6f)
                lineTo(4f, 8f)
                verticalLineToRelative(12f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(4f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(8f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(8f)
                arcToRelative(4f, 4f, 0f, false, false, -3.98f, 3.6f)
                close()
                moveTo(18f, 24f)
                verticalLineToRelative(1f)
                arcToRelative(3f, 3f, 0f, false, false, 0.17f, 1f)
                horizontalLineToRelative(-4.34f)
                arcToRelative(3f, 3f, 0f, false, false, 0.17f, -1f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(6f, -2f)
                horizontalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                horizontalLineToRelative(20f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                close()
            }
        }.build()
        return _DesktopMac32!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopMac32: ImageVector? = null
