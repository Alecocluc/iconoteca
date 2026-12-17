package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarCheckmarkCenter32: ImageVector
    get() {
        if (_CalendarCheckmarkCenter32 != null) {
            return _CalendarCheckmarkCenter32!!
        }
        _CalendarCheckmarkCenter32 = ImageVector.Builder(
            name = "CalendarCheckmarkCenter32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                close()
                moveTo(5f, 11f)
                verticalLineToRelative(13.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 27f)
                horizontalLineToRelative(17f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(11f)
                horizontalLineTo(5f)
                close()
                moveToRelative(15.8f, 3.3f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, 1.4f)
                lineToRelative(-7f, 7f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1.33f, -1.48f)
                lineToRelative(0.08f, 0.07f)
                lineToRelative(2.79f, 2.8f)
                lineToRelative(6.3f, -6.3f)
                close()
                moveTo(7.5f, 5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5f, 7.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(22f)
                verticalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 24.5f, 5f)
                horizontalLineToRelative(-17f)
                close()
            }
        }.build()
        return _CalendarCheckmarkCenter32!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarCheckmarkCenter32: ImageVector? = null
