package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarPattern16: ImageVector
    get() {
        if (_CalendarPattern16 != null) {
            return _CalendarPattern16!!
        }
        _CalendarPattern16 = ImageVector.Builder(
            name = "CalendarPattern16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.75f, 2f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 4.75f)
                verticalLineToRelative(6.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.75f, 14f)
                horizontalLineToRelative(6.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 14f, 11.25f)
                verticalLineToRelative(-6.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 11.25f, 2f)
                horizontalLineToRelative(-6.5f)
                close()
                moveTo(3.5f, 4.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(6.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineTo(6f)
                horizontalLineToRelative(-9f)
                verticalLineTo(4.75f)
                close()
                moveTo(11.7f, 7f)
                horizontalLineToRelative(0.8f)
                verticalLineToRelative(0.8f)
                lineTo(10.3f, 10f)
                horizontalLineTo(8.7f)
                lineToRelative(3f, -3f)
                close()
                moveToRelative(-1.4f, 0f)
                lineToRelative(-3f, 3f)
                horizontalLineTo(5.7f)
                lineToRelative(3f, -3f)
                horizontalLineToRelative(1.6f)
                close()
                moveToRelative(-6f, 3f)
                horizontalLineToRelative(-0.8f)
                verticalLineToRelative(-0.8f)
                lineTo(5.7f, 7f)
                horizontalLineToRelative(1.6f)
                lineToRelative(-3f, 3f)
                close()
                moveToRelative(-0.8f, -2.2f)
                verticalLineTo(7f)
                horizontalLineToRelative(0.8f)
                lineToRelative(-0.8f, 0.8f)
                close()
                moveToRelative(8.2f, 2.2f)
                lineToRelative(0.8f, -0.8f)
                verticalLineToRelative(0.8f)
                horizontalLineToRelative(-0.8f)
                close()
            }
        }.build()
        return _CalendarPattern16!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarPattern16: ImageVector? = null
