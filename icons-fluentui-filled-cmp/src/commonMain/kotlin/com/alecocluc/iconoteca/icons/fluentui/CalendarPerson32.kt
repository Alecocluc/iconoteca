package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarPerson32: ImageVector
    get() {
        if (_CalendarPerson32 != null) {
            return _CalendarPerson32!!
        }
        _CalendarPerson32 = ImageVector.Builder(
            name = "CalendarPerson32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineTo(9f)
                horizontalLineTo(3f)
                verticalLineTo(7.5f)
                close()
                moveTo(3f, 11f)
                horizontalLineToRelative(26f)
                verticalLineToRelative(5f)
                arcToRelative(5f, 5f, 0f, true, false, -7.57f, 6.5f)
                horizontalLineToRelative(-0.01f)
                arcToRelative(3.93f, 3.93f, 0f, false, false, -3.92f, 3.94f)
                curveToRelative(0f, 0.88f, 0.23f, 1.77f, 0.71f, 2.56f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineTo(11f)
                close()
                moveToRelative(25.5f, 8f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
                moveToRelative(2.5f, 7.44f)
                curveToRelative(0f, 2.02f, -1.71f, 4.06f, -6f, 4.06f)
                reflectiveCurveToRelative(-6f, -2.03f, -6f, -4.06f)
                arcTo(2.43f, 2.43f, 0f, false, true, 21.42f, 24f)
                horizontalLineToRelative(7.16f)
                curveToRelative(1.34f, 0f, 2.42f, 1.1f, 2.42f, 2.44f)
                close()
            }
        }.build()
        return _CalendarPerson32!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarPerson32: ImageVector? = null
