package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarCheckmarkCenter48: ImageVector
    get() {
        if (_CalendarCheckmarkCenter48 != null) {
            return _CalendarCheckmarkCenter48!!
        }
        _CalendarCheckmarkCenter48 = ImageVector.Builder(
            name = "CalendarCheckmarkCenter48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(35.75f, 6f)
                curveTo(39.2f, 6f, 42f, 8.8f, 42f, 12.25f)
                verticalLineToRelative(23.5f)
                curveTo(42f, 39.2f, 39.2f, 42f, 35.75f, 42f)
                horizontalLineToRelative(-23.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 6f, 35.75f)
                verticalLineToRelative(-23.5f)
                curveTo(6f, 8.8f, 8.8f, 6f, 12.25f, 6f)
                horizontalLineToRelative(23.5f)
                close()
                moveTo(8.5f, 35.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineToRelative(23.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, -3.75f)
                verticalLineTo(16.5f)
                horizontalLineToRelative(-31f)
                verticalLineToRelative(19.25f)
                close()
                moveToRelative(22.37f, -14.13f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.77f, 1.76f)
                lineTo(22.39f, 33.64f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.77f, 0f)
                lineToRelative(-5f, -5f)
                lineToRelative(-0.09f, -0.1f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, -1.76f)
                lineToRelative(0.1f, 0.09f)
                lineToRelative(4.11f, 4.11f)
                lineToRelative(9.37f, -9.36f)
                close()
                moveTo(12.25f, 8.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineTo(14f)
                horizontalLineToRelative(31f)
                verticalLineToRelative(-1.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineToRelative(-23.5f)
                close()
            }
        }.build()
        return _CalendarCheckmarkCenter48!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarCheckmarkCenter48: ImageVector? = null
