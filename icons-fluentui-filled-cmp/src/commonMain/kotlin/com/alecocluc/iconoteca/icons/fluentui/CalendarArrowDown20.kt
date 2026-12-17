package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarArrowDown20: ImageVector
    get() {
        if (_CalendarArrowDown20 != null) {
            return _CalendarArrowDown20!!
        }
        _CalendarArrowDown20 = ImageVector.Builder(
            name = "CalendarArrowDown20",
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
                verticalLineTo(6f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(17f, 7f)
                horizontalLineTo(3f)
                verticalLineToRelative(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineToRelative(4.1f)
                arcTo(5.5f, 5.5f, 0f, false, true, 17f, 9.6f)
                verticalLineTo(7f)
                close()
                moveToRelative(2f, 7.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4.85f, 2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, 0.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, -0.15f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(15f, 15.29f)
                verticalLineTo(12.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(2.8f)
                lineToRelative(-1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                close()
            }
        }.build()
        return _CalendarArrowDown20!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarArrowDown20: ImageVector? = null
