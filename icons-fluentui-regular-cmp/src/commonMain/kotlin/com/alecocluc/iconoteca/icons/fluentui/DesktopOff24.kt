package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DesktopOff24: ImageVector
    get() {
        if (_DesktopOff24 != null) {
            return _DesktopOff24!!
        }
        _DesktopOff24 = ImageVector.Builder(
            name = "DesktopOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(0.4f, 0.4f)
                curveTo(2.25f, 4.1f, 2f, 4.65f, 2f, 5.26f)
                verticalLineToRelative(10.66f)
                arcTo(2.25f, 2.25f, 0f, false, false, 4.26f, 18f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(2.49f)
                horizontalLineTo(6.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(10.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                horizontalLineTo(15.5f)
                verticalLineTo(18f)
                horizontalLineToRelative(1.44f)
                lineToRelative(3.78f, 3.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveTo(15.44f, 16.5f)
                horizontalLineTo(4.15f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.65f, -0.75f)
                verticalLineTo(5.15f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.19f, -0.4f)
                lineTo(15.44f, 16.5f)
                close()
                moveToRelative(4.3f, 0f)
                horizontalLineToRelative(-0.06f)
                lineToRelative(1.2f, 1.2f)
                arcTo(2.25f, 2.25f, 0f, false, false, 22f, 15.75f)
                verticalLineTo(5.1f)
                arcTo(2.25f, 2.25f, 0f, false, false, 19.74f, 3f)
                horizontalLineTo(6.18f)
                lineToRelative(1.5f, 1.5f)
                horizontalLineToRelative(12.17f)
                curveToRelative(0.37f, 0.06f, 0.65f, 0.37f, 0.65f, 0.75f)
                verticalLineToRelative(10.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, 0.65f)
                close()
                moveTo(14f, 18f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(-4f)
                verticalLineTo(18f)
                horizontalLineToRelative(4f)
                close()
            }
        }.build()
        return _DesktopOff24!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopOff24: ImageVector? = null
