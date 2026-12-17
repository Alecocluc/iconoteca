package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DesktopArrowDown48: ImageVector
    get() {
        if (_DesktopArrowDown48 != null) {
            return _DesktopArrowDown48!!
        }
        _DesktopArrowDown48 = ImageVector.Builder(
            name = "DesktopArrowDown48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(46f, 13f)
                arcToRelative(11f, 11f, 0f, true, true, -22f, 0f)
                arcToRelative(11f, 11f, 0f, false, true, 22f, 0f)
                close()
                moveTo(35f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(11.59f)
                lineToRelative(-3.3f, -3.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(5f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineToRelative(5f, -5f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.42f)
                lineTo(36f, 17.6f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
                moveToRelative(6.5f, 27.75f)
                verticalLineToRelative(-8.49f)
                curveToRelative(0.9f, -0.52f, 1.75f, -1.16f, 2.5f, -1.88f)
                verticalLineToRelative(10.37f)
                curveTo(44f, 35.1f, 42.1f, 37f, 39.75f, 37f)
                horizontalLineTo(31f)
                verticalLineToRelative(3.5f)
                horizontalLineToRelative(2.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-19.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineTo(17f)
                verticalLineTo(37f)
                horizontalLineTo(8.25f)
                arcTo(4.25f, 4.25f, 0f, false, true, 4f, 32.75f)
                verticalLineTo(9.25f)
                curveTo(4f, 6.9f, 5.9f, 5f, 8.25f, 5f)
                horizontalLineToRelative(16.5f)
                arcToRelative(13f, 13f, 0f, false, false, -1.53f, 2.5f)
                horizontalLineTo(8.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(23.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(31.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                close()
                moveToRelative(-13f, 7.75f)
                verticalLineTo(37f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(3.5f)
                horizontalLineToRelative(9f)
                close()
            }
        }.build()
        return _DesktopArrowDown48!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopArrowDown48: ImageVector? = null
