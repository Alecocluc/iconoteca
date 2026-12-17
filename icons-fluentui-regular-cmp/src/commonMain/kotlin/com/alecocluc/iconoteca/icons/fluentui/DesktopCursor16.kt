package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DesktopCursor16: ImageVector
    get() {
        if (_DesktopCursor16 != null) {
            return _DesktopCursor16!!
        }
        _DesktopCursor16 = ImageVector.Builder(
            name = "DesktopCursor16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1f)
                horizontalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(8f)
                verticalLineToRelative(-1f)
                horizontalLineTo(7f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-1f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(5.97f)
                lineToRelative(0.82f, 0.86f)
                arcTo(2f, 2f, 0f, false, false, 14f, 10f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(5.86f, 6.15f)
                arcTo(0.5f, 0.5f, 0f, false, false, 9f, 8.5f)
                verticalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.9f, 0.3f)
                lineToRelative(1.38f, -1.91f)
                lineToRelative(2.4f, 0.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.47f, -0.83f)
                lineTo(9.86f, 8.15f)
                close()
            }
        }.build()
        return _DesktopCursor16!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopCursor16: ImageVector? = null
