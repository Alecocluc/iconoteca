package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarWeekNumbers20: ImageVector
    get() {
        if (_CalendarWeekNumbers20 != null) {
            return _CalendarWeekNumbers20!!
        }
        _CalendarWeekNumbers20 = ImageVector.Builder(
            name = "CalendarWeekNumbers20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 5.5f)
                verticalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(4f, 5.5f)
                curveTo(4f, 4.67f, 4.67f, 4f, 5.5f, 4f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-9f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 14.5f)
                verticalLineToRelative(-9f)
                close()
                moveToRelative(3f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-1f)
                close()
                moveTo(6.5f, 9f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(0.5f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-1f)
                close()
            }
        }.build()
        return _CalendarWeekNumbers20!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarWeekNumbers20: ImageVector? = null
