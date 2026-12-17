package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarCheckmarkCenter48: ImageVector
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
                moveTo(42f, 35.75f)
                curveTo(42f, 39.2f, 39.2f, 42f, 35.75f, 42f)
                horizontalLineToRelative(-23.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 6f, 35.75f)
                verticalLineTo(16.5f)
                horizontalLineToRelative(36f)
                verticalLineToRelative(19.25f)
                close()
                moveToRelative(-9.36f, -13.13f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.77f, 0f)
                lineToRelative(-9.37f, 9.36f)
                lineToRelative(-4.11f, -4.11f)
                lineToRelative(-0.1f, -0.09f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 1.76f)
                lineToRelative(0.09f, 0.1f)
                lineToRelative(5f, 5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.77f, 0f)
                lineToRelative(10.25f, -10.26f)
                curveToRelative(0.49f, -0.48f, 0.49f, -1.28f, 0f, -1.76f)
                close()
                moveTo(35.75f, 6f)
                curveTo(39.2f, 6f, 42f, 8.8f, 42f, 12.25f)
                verticalLineTo(14f)
                horizontalLineTo(6f)
                verticalLineToRelative(-1.75f)
                curveTo(6f, 8.8f, 8.8f, 6f, 12.25f, 6f)
                horizontalLineToRelative(23.5f)
                close()
            }
        }.build()
        return _CalendarCheckmarkCenter48!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarCheckmarkCenter48: ImageVector? = null
