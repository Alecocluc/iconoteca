package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarPerson24: ImageVector
    get() {
        if (_CalendarPerson24 != null) {
            return _CalendarPerson24!!
        }
        _CalendarPerson24 = ImageVector.Builder(
            name = "CalendarPerson24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 12.05f)
                verticalLineTo(8.5f)
                horizontalLineTo(3f)
                verticalLineToRelative(9.25f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(6.92f)
                arcToRelative(3.74f, 3.74f, 0f, false, true, -0.17f, -1.13f)
                verticalLineToRelative(-0.1f)
                arcTo(2.77f, 2.77f, 0f, false, true, 15.77f, 17f)
                horizontalLineToRelative(0.28f)
                arcToRelative(3.49f, 3.49f, 0f, false, true, 2.45f, -6f)
                curveToRelative(0.98f, 0f, 1.86f, 0.4f, 2.5f, 1.05f)
                close()
                moveToRelative(0f, -5.8f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineTo(7f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(-0.75f)
                close()
                moveToRelative(0f, 8.25f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveToRelative(2f, 5.38f)
                curveToRelative(0f, 1.55f, -1.29f, 3.12f, -4.5f, 3.12f)
                reflectiveCurveTo(14f, 21.44f, 14f, 19.87f)
                verticalLineToRelative(-0.1f)
                curveToRelative(0f, -0.98f, 0.8f, -1.77f, 1.77f, -1.77f)
                horizontalLineToRelative(5.46f)
                curveToRelative(0.98f, 0f, 1.77f, 0.8f, 1.77f, 1.77f)
                verticalLineToRelative(0.1f)
                close()
            }
        }.build()
        return _CalendarPerson24!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarPerson24: ImageVector? = null
