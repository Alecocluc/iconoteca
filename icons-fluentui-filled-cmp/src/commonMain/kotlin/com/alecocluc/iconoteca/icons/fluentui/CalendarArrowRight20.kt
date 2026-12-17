package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarArrowRight20: ImageVector
    get() {
        if (_CalendarArrowRight20 != null) {
            return _CalendarArrowRight20!!
        }
        _CalendarArrowRight20 = ImageVector.Builder(
            name = "CalendarArrowRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 5.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(-0.5f)
                close()
                moveToRelative(0f, 4.1f)
                verticalLineTo(7f)
                horizontalLineTo(3f)
                verticalLineToRelative(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineToRelative(4.1f)
                arcTo(5.5f, 5.5f, 0f, false, true, 17f, 9.6f)
                close()
                moveToRelative(2f, 4.9f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.15f, 0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.15f, -0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, -0.35f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(15.29f, 14f)
                horizontalLineTo(12.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2.8f)
                lineToRelative(-1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2f, -2f)
                close()
            }
        }.build()
        return _CalendarArrowRight20!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarArrowRight20: ImageVector? = null
