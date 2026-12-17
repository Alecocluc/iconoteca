package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DesktopArrowDownOff48: ImageVector
    get() {
        if (_DesktopArrowDownOff48 != null) {
            return _DesktopArrowDownOff48!!
        }
        _DesktopArrowDownOff48 = ImageVector.Builder(
            name = "DesktopArrowDownOff48",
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
                curveToRelative(0f, 1.8f, -1.12f, 3.34f, -2.7f, 3.96f)
                lineToRelative(-2.2f, -2.21f)
                horizontalLineToRelative(0.65f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                close()
                moveToRelative(-8.77f, 1.75f)
                lineTo(6.7f, 8.46f)
                curveToRelative(-0.12f, 0.24f, -0.19f, 0.5f, -0.19f, 0.79f)
                verticalLineToRelative(23.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(24.48f)
                close()
                moveToRelative(2.5f, 2.5f)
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
                curveToRelative(0f, -0.98f, 0.33f, -1.88f, 0.89f, -2.6f)
                lineToRelative(-0.52f, -0.52f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 1.76f, -1.76f)
                lineToRelative(37.5f, 37.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, 1.76f)
                lineTo(35.23f, 37f)
                close()
                moveTo(23.22f, 7.5f)
                horizontalLineTo(12.1f)
                lineTo(9.6f, 5f)
                horizontalLineToRelative(15.15f)
                arcToRelative(13f, 13f, 0f, false, false, -1.53f, 2.5f)
                close()
                moveToRelative(5.28f, 33f)
                verticalLineTo(37f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(3.5f)
                horizontalLineToRelative(9f)
                close()
            }
        }.build()
        return _DesktopArrowDownOff48!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopArrowDownOff48: ImageVector? = null
