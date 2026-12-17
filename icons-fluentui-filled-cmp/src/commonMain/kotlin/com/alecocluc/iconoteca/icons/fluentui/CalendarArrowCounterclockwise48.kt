package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarArrowCounterclockwise48: ImageVector
    get() {
        if (_CalendarArrowCounterclockwise48 != null) {
            return _CalendarArrowCounterclockwise48!!
        }
        _CalendarArrowCounterclockwise48 = ImageVector.Builder(
            name = "CalendarArrowCounterclockwise48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.25f, 6f)
                arcTo(6.25f, 6.25f, 0f, false, false, 6f, 12.25f)
                verticalLineTo(18f)
                lineToRelative(-1.93f, -1.7f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.64f, 1.9f)
                lineToRelative(4f, 3.5f)
                curveToRelative(0.47f, 0.4f, 1.17f, 0.4f, 1.64f, 0f)
                lineToRelative(4f, -3.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.64f, -1.9f)
                lineTo(8.5f, 18f)
                verticalLineToRelative(-4f)
                horizontalLineTo(42f)
                verticalLineToRelative(-1.75f)
                curveTo(42f, 8.8f, 39.2f, 6f, 35.75f, 6f)
                horizontalLineToRelative(-23.5f)
                close()
                moveTo(6f, 23.75f)
                curveToRelative(1.12f, 0.47f, 2.44f, 0.28f, 3.39f, -0.55f)
                lineToRelative(4f, -3.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 1.02f, -3.2f)
                horizontalLineTo(42f)
                verticalLineToRelative(19.25f)
                curveTo(42f, 39.2f, 39.2f, 42f, 35.75f, 42f)
                horizontalLineToRelative(-23.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 6f, 35.75f)
                verticalLineToRelative(-12f)
                close()
                moveTo(15.5f, 26f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
                moveToRelative(6f, -2.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                close()
                moveToRelative(11f, 2.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
                moveTo(13f, 31.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                close()
                moveTo(24f, 34f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
            }
        }.build()
        return _CalendarArrowCounterclockwise48!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarArrowCounterclockwise48: ImageVector? = null
