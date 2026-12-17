package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarVideo20: ImageVector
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
                moveTo(4.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineTo(5f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(-0.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 11.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(7f, 1f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(5f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.5f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineToRelative(7f)
                close()
                moveTo(6f, 11.5f)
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
                moveToRelative(12.6f, -0.45f)
                lineToRelative(-2.6f, 1.8f)
                verticalLineToRelative(2.3f)
                lineToRelative(2.6f, 1.8f)
                curveToRelative(0.17f, 0.12f, 0.4f, 0f, 0.4f, -0.2f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -0.2f, -0.23f, -0.32f, -0.4f, -0.2f)
                close()
                moveTo(8.5f, 10f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-5f)
                close()
            }
        }.build()
        return _CalendarVideo20!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarVideo20: ImageVector? = null
