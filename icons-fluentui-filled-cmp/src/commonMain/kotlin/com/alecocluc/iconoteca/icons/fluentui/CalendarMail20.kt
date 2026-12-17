package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarMail20: ImageVector
    get() {
        if (_CalendarMail20 != null) {
            return _CalendarMail20!!
        }
        _CalendarMail20 = ImageVector.Builder(
            name = "CalendarMail20",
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
                verticalLineTo(5f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(14f, 6f)
                horizontalLineTo(2f)
                verticalLineToRelative(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineTo(5f)
                verticalLineToRelative(-3f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(6f)
                verticalLineTo(6f)
                close()
                moveToRelative(-7.93f, 4.48f)
                arcTo(2f, 2f, 0f, false, true, 8f, 9f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 1.93f, 1.48f)
                lineTo(12f, 13.96f)
                lineToRelative(-5.93f, -3.48f)
                close()
                moveToRelative(6.31f, 4.42f)
                lineTo(18f, 11.6f)
                verticalLineTo(16f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-4.4f)
                lineToRelative(5.62f, 3.3f)
                curveToRelative(0.23f, 0.14f, 0.53f, 0.14f, 0.76f, 0f)
                close()
            }
        }.build()
        return _CalendarMail20!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarMail20: ImageVector? = null
