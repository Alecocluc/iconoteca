package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarCheckmarkCenter16: ImageVector
    get() {
        if (_CalendarCheckmarkCenter16 != null) {
            return _CalendarCheckmarkCenter16!!
        }
        _CalendarCheckmarkCenter16 = ImageVector.Builder(
            name = "CalendarCheckmarkCenter16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 11.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(5.5f)
                close()
                moveToRelative(-3.4f, -3.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-2.65f, 2.64f)
                lineTo(6.1f, 9.15f)
                lineToRelative(-0.07f, -0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.63f, 0.77f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
                moveTo(11.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineTo(5f)
                horizontalLineTo(2f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                close()
            }
        }.build()
        return _CalendarCheckmarkCenter16!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarCheckmarkCenter16: ImageVector? = null
