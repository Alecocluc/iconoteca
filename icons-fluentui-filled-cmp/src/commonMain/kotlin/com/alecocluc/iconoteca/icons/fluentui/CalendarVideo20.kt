package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarVideo20: ImageVector
    get() {
        if (_CalendarVideo20 != null) {
            return _CalendarVideo20!!
        }
        _CalendarVideo20 = ImageVector.Builder(
            name = "CalendarVideo20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineTo(5f)
                horizontalLineTo(2f)
                verticalLineToRelative(-0.5f)
                close()
                moveTo(2f, 6f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(2f)
                horizontalLineTo(8.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 5f, 11.5f)
                verticalLineTo(14f)
                horizontalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineTo(6f)
                close()
                moveToRelative(4f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 8.5f, 9f)
                horizontalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(0.13f)
                lineToRelative(2.04f, -1.4f)
                curveToRelative(0.82f, -0.58f, 1.96f, 0.01f, 1.96f, 1.02f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 1f, -1.14f, 1.6f, -1.96f, 1.03f)
                lineTo(16f, 16.38f)
                verticalLineToRelative(0.12f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6f, 16.5f)
                verticalLineToRelative(-5f)
                close()
            }
        }.build()
        return _CalendarVideo20!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarVideo20: ImageVector? = null
