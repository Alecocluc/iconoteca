package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarCheckmarkCenter32: ImageVector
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
                moveTo(29f, 24.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(26f)
                verticalLineToRelative(13.5f)
                close()
                moveToRelative(-6.8f, -9.2f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineToRelative(-6.3f, 6.29f)
                lineToRelative(-2.8f, -2.8f)
                lineToRelative(-0.07f, -0.07f)
                arcToRelative(1f, 1f, 0f, false, false, -1.34f, 1.49f)
                lineToRelative(3.5f, 3.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 0f)
                lineToRelative(7f, -7f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.42f)
                close()
                moveTo(24.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineTo(9f)
                horizontalLineTo(3f)
                verticalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                close()
            }
        }.build()
        return _CalendarCheckmarkCenter32!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarCheckmarkCenter32: ImageVector? = null
