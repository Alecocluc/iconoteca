package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarCheckmarkCenter20: ImageVector
    get() {
        if (_CalendarCheckmarkCenter20 != null) {
            return _CalendarCheckmarkCenter20!!
        }
        _CalendarCheckmarkCenter20 = ImageVector.Builder(
            name = "CalendarCheckmarkCenter20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineToRelative(9f)
                close()
                moveTo(4f, 14.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(7f)
                horizontalLineTo(4f)
                verticalLineToRelative(7.5f)
                close()
                moveToRelative(8.65f, -5.35f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineToRelative(-4f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.63f, -0.77f)
                lineToRelative(0.07f, 0.07f)
                lineTo(9f, 12.79f)
                lineToRelative(3.65f, -3.64f)
                close()
                moveTo(5.5f, 4f)
                curveTo(4.67f, 4f, 4f, 4.67f, 4f, 5.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                close()
            }
        }.build()
        return _CalendarCheckmarkCenter20!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarCheckmarkCenter20: ImageVector? = null
