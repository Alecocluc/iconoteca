package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarCheckmarkCenter20: ImageVector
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
                moveTo(17f, 14.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(7.5f)
                close()
                moveToRelative(-3.65f, -5.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(9f, 12.79f)
                lineToRelative(-1.65f, -1.64f)
                lineToRelative(-0.07f, -0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.63f, 0.77f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(4f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
                moveTo(14.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineTo(6f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineToRelative(9f)
                close()
            }
        }.build()
        return _CalendarCheckmarkCenter20!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarCheckmarkCenter20: ImageVector? = null
