package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DesktopCursor24: ImageVector
    get() {
        if (_DesktopCursor24 != null) {
            return _DesktopCursor24!!
        }
        _DesktopCursor24 = ImageVector.Builder(
            name = "DesktopCursor24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineTo(8.5f)
                verticalLineTo(18f)
                horizontalLineTo(4.25f)
                curveToRelative(-1.2f, 0f, -2.17f, -0.92f, -2.24f, -2.1f)
                lineTo(2f, 15.76f)
                verticalLineTo(5.25f)
                curveToRelative(0f, -1.2f, 0.93f, -2.17f, 2.1f, -2.24f)
                lineTo(4.25f, 3f)
                horizontalLineToRelative(15.5f)
                curveToRelative(1.19f, 0f, 2.16f, 0.93f, 2.24f, 2.1f)
                verticalLineToRelative(10.65f)
                curveToRelative(0f, 0.37f, -0.08f, 0.72f, -0.24f, 1.03f)
                lineTo(20.5f, 15.4f)
                verticalLineTo(5.25f)
                curveToRelative(0f, -0.38f, -0.28f, -0.7f, -0.65f, -0.74f)
                lineToRelative(-0.1f, -0.01f)
                horizontalLineTo(4.25f)
                curveToRelative(-0.38f, 0f, -0.7f, 0.28f, -0.74f, 0.65f)
                lineToRelative(-0.01f, 0.1f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 0.38f, 0.28f, 0.7f, 0.65f, 0.75f)
                horizontalLineTo(14f)
                verticalLineTo(18f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(4f)
                verticalLineTo(22f)
                horizontalLineTo(6.75f)
                close()
                moveToRelative(8.74f, -9.95f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.82f, 0.2f)
                lineToRelative(6.37f, 7.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, 1.23f)
                lineToRelative(-3.54f, -0.88f)
                lineToRelative(-2.03f, 3.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.37f, -0.42f)
                verticalLineToRelative(-9.5f)
                curveToRelative(0f, -0.31f, 0.2f, -0.59f, 0.49f, -0.7f)
                close()
            }
        }.build()
        return _DesktopCursor24!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopCursor24: ImageVector? = null
