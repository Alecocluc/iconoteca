package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarMail16: ImageVector
    get() {
        if (_CalendarMail16 != null) {
            return _CalendarMail16!!
        }
        _CalendarMail16 = ImageVector.Builder(
            name = "CalendarMail16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 3.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 1f)
                horizontalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 11f, 3.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(-1f)
                verticalLineTo(4f)
                horizontalLineTo(2f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(4f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 8.5f)
                verticalLineToRelative(-5f)
                close()
                moveTo(3.5f, 2f)
                curveToRelative(-0.65f, 0f, -1.2f, 0.42f, -1.41f, 1f)
                horizontalLineTo(9.9f)
                curveToRelative(-0.2f, -0.58f, -0.76f, -1f, -1.41f, -1f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(5f, 8.5f)
                curveTo(5f, 7.67f, 5.67f, 7f, 6.5f, 7f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 13.5f)
                verticalLineToRelative(-5f)
                close()
                moveTo(6.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(0.44f)
                lineToRelative(4f, 2f)
                lineToRelative(4f, -2f)
                verticalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(6f, 13.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-3.44f)
                lineToRelative(-3.78f, 1.89f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.44f, 0f)
                lineTo(6f, 10.05f)
                verticalLineToRelative(3.45f)
                close()
            }
        }.build()
        return _CalendarMail16!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarMail16: ImageVector? = null
