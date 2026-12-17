package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarArrowCounterclockwise16: ImageVector
    get() {
        if (_CalendarArrowCounterclockwise16 != null) {
            return _CalendarArrowCounterclockwise16!!
        }
        _CalendarArrowCounterclockwise16 = ImageVector.Builder(
            name = "CalendarArrowCounterclockwise16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 6f)
                verticalLineToRelative(5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineTo(8.91f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.56f, -0.35f)
                lineToRelative(1.5f, -1.5f)
                curveToRelative(0.3f, -0.3f, 0.44f, -0.68f, 0.44f, -1.06f)
                horizontalLineTo(14f)
                close()
                moveTo(5.25f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveTo(8f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcTo(0.75f, 0.75f, 0f, false, false, 8f, 9f)
                close()
                moveToRelative(0f, 2.5f)
                arcTo(0.75f, 0.75f, 0f, true, false, 8f, 10f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveTo(10.75f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveTo(5.12f, 5f)
                horizontalLineTo(14f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(1.8f)
                lineToRelative(-0.65f, -0.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineTo(3f, 6.29f)
                verticalLineTo(4.9f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5.12f, 5f)
                close()
            }
        }.build()
        return _CalendarArrowCounterclockwise16!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarArrowCounterclockwise16: ImageVector? = null
