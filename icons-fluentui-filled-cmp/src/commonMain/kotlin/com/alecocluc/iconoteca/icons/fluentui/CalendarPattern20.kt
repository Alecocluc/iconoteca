package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarPattern20: ImageVector
    get() {
        if (_CalendarPattern20 != null) {
            return _CalendarPattern20!!
        }
        _CalendarPattern20 = ImageVector.Builder(
            name = "CalendarPattern20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 3f)
                horizontalLineToRelative(8.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 17f, 5.75f)
                verticalLineToRelative(8.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 14.25f, 17f)
                horizontalLineToRelative(-8.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 3f, 14.25f)
                verticalLineToRelative(-8.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5.75f, 3f)
                close()
                moveTo(4.5f, 5.75f)
                verticalLineTo(7f)
                horizontalLineToRelative(11f)
                verticalLineTo(5.75f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-8.5f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                close()
                moveTo(14.7f, 8f)
                lineToRelative(-4f, 4f)
                horizontalLineToRelative(2.6f)
                lineToRelative(2.2f, -2.2f)
                verticalLineTo(8f)
                horizontalLineToRelative(-0.8f)
                close()
                moveToRelative(-1.4f, 0f)
                horizontalLineToRelative(-2.6f)
                lineToRelative(-4f, 4f)
                horizontalLineToRelative(2.6f)
                lineToRelative(4f, -4f)
                close()
                moveToRelative(-8f, 4f)
                lineToRelative(4f, -4f)
                horizontalLineTo(6.7f)
                lineToRelative(-2.2f, 2.2f)
                verticalLineTo(12f)
                horizontalLineToRelative(0.8f)
                close()
                moveToRelative(-0.8f, -3.2f)
                lineToRelative(0.8f, -0.8f)
                horizontalLineToRelative(-0.8f)
                verticalLineToRelative(0.8f)
                close()
                moveTo(14.7f, 12f)
                horizontalLineToRelative(0.8f)
                verticalLineToRelative(-0.8f)
                lineToRelative(-0.8f, 0.8f)
                close()
            }
        }.build()
        return _CalendarPattern20!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarPattern20: ImageVector? = null
