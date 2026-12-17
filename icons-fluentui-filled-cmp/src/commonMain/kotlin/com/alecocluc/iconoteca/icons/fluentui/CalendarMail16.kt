package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarMail16: ImageVector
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
                moveTo(1.05f, 3f)
                horizontalLineToRelative(9.9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8.5f, 1f)
                horizontalLineToRelative(-5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.45f, 2f)
                close()
                moveTo(11f, 4f)
                horizontalLineTo(1f)
                verticalLineToRelative(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3.5f, 11f)
                horizontalLineTo(4f)
                verticalLineTo(8.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 6f)
                horizontalLineTo(11f)
                verticalLineTo(4f)
                close()
                moveToRelative(-1.22f, 7.95f)
                lineTo(5f, 9.55f)
                verticalLineToRelative(3.95f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(9.56f)
                lineToRelative(-4.78f, 2.39f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.44f, 0f)
                close()
                moveTo(6.5f, 7f)
                curveToRelative(-0.8f, 0f, -1.47f, 0.64f, -1.5f, 1.44f)
                lineToRelative(5f, 2.5f)
                lineToRelative(5f, -2.5f)
                arcTo(1.5f, 1.5f, 0f, false, false, 13.5f, 7f)
                horizontalLineToRelative(-7f)
                close()
            }
        }.build()
        return _CalendarMail16!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarMail16: ImageVector? = null
