package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarAssistant20: ImageVector
    get() {
        if (_CalendarAssistant20 != null) {
            return _CalendarAssistant20!!
        }
        _CalendarAssistant20 = ImageVector.Builder(
            name = "CalendarAssistant20",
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
                verticalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineToRelative(4.1f)
                curveToRelative(-0.16f, -0.32f, -0.3f, -0.65f, -0.4f, -1f)
                horizontalLineTo(5.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 14.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(2.2f)
                curveToRelative(0.35f, 0.1f, 0.68f, 0.24f, 1f, 0.4f)
                verticalLineTo(5.5f)
                close()
                moveTo(5.5f, 4f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(6f)
                horizontalLineTo(4f)
                verticalLineToRelative(-0.5f)
                curveTo(4f, 4.67f, 4.67f, 4f, 5.5f, 4f)
                close()
                moveTo(19f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-5.12f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, 0.33f)
                lineToRelative(-0.88f, 2.5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 13f, 15f)
                horizontalLineToRelative(0.78f)
                lineToRelative(-0.51f, 1.87f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.9f, 0.4f)
                lineToRelative(2.25f, -3.5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 16f, 13f)
                horizontalLineToRelative(-0.75f)
                lineToRelative(0.28f, -0.84f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, -0.66f)
                horizontalLineToRelative(-1.18f)
                close()
            }
        }.build()
        return _CalendarAssistant20!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarAssistant20: ImageVector? = null
