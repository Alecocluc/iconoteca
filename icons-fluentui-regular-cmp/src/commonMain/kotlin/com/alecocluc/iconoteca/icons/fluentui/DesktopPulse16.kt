package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DesktopPulse16: ImageVector
    get() {
        if (_DesktopPulse16 != null) {
            return _DesktopPulse16!!
        }
        _DesktopPulse16 = ImageVector.Builder(
            name = "DesktopPulse16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.01f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(1f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(14f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4.01f)
                close()
                moveToRelative(-2f, 8f)
                verticalLineToRelative(-0.75f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(0.74f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-0.74f)
                horizontalLineTo(14f)
                verticalLineToRelative(0.74f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-2f)
                verticalLineTo(13f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(4.53f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(-2f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                close()
                moveToRelative(7f, 2f)
                horizontalLineTo(7f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1f)
                close()
                moveTo(6.47f, 4.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.9f, -0.04f)
                lineTo(4.2f, 7f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.45f, -0.28f)
                lineToRelative(1f, -2f)
                lineToRelative(1.58f, 3.96f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.91f, 0.04f)
                lineTo(10f, 6.62f)
                lineToRelative(0.56f, 1.1f)
                arcTo(0.5f, 0.5f, 0f, false, false, 11f, 8f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2.19f)
                lineToRelative(-0.86f, -1.73f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.9f, 0f)
                lineToRelative(-1.5f, 3f)
                lineToRelative(-1.58f, -3.96f)
                close()
            }
        }.build()
        return _DesktopPulse16!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopPulse16: ImageVector? = null
