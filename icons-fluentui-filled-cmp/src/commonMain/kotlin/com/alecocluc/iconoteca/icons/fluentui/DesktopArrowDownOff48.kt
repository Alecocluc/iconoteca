package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DesktopArrowDownOff48: ImageVector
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
                moveTo(35f, 24f)
                arcToRelative(11f, 11f, 0f, true, false, 0f, -22f)
                arcToRelative(11f, 11f, 0f, false, false, 0f, 22f)
                close()
                moveToRelative(1f, -18f)
                verticalLineToRelative(11.59f)
                lineToRelative(3.3f, -3.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 1.42f)
                lineToRelative(-5f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineToRelative(-5f, -5f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, -1.42f)
                lineToRelative(3.3f, 3.3f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                close()
                moveToRelative(5.3f, 30.7f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 2.7f, -3.95f)
                verticalLineTo(22.38f)
                arcToRelative(12.96f, 12.96f, 0f, false, true, -14.73f, 2.3f)
                lineTo(41.3f, 36.7f)
                close()
                moveTo(23.33f, 18.74f)
                arcTo(12.95f, 12.95f, 0f, false, true, 24.75f, 5f)
                horizontalLineTo(9.6f)
                lineToRelative(13.73f, 13.73f)
                close()
                moveTo(4.89f, 6.65f)
                arcTo(4.23f, 4.23f, 0f, false, false, 4f, 9.25f)
                verticalLineToRelative(23.5f)
                curveTo(4f, 35.1f, 5.9f, 37f, 8.25f, 37f)
                horizontalLineTo(17f)
                verticalLineToRelative(3.5f)
                horizontalLineToRelative(-2.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(19.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(31f)
                verticalLineTo(37f)
                horizontalLineToRelative(4.23f)
                lineToRelative(6.64f, 6.63f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, -1.76f)
                lineTo(6.13f, 4.37f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.76f, 1.76f)
                lineToRelative(0.52f, 0.52f)
                close()
                moveTo(19.5f, 37f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(3.5f)
                horizontalLineToRelative(-9f)
                verticalLineTo(37f)
                close()
            }
        }.build()
        return _DesktopArrowDownOff48!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopArrowDownOff48: ImageVector? = null
