package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarTemplate24: ImageVector
    get() {
        if (_CalendarTemplate24 != null) {
            return _CalendarTemplate24!!
        }
        _CalendarTemplate24 = ImageVector.Builder(
            name = "CalendarTemplate24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 5.25f)
                curveTo(2f, 3.45f, 3.46f, 2f, 5.25f, 2f)
                horizontalLineToRelative(10.5f)
                curveTo(17.55f, 2f, 19f, 3.46f, 19f, 5.25f)
                verticalLineTo(9f)
                horizontalLineTo(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3f)
                curveToRelative(-0.47f, 0.63f, -0.75f, 1.4f, -0.75f, 2.25f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.26f, 0.03f, 0.5f, 0.08f, 0.75f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 16.75f)
                verticalLineTo(5.25f)
                close()
                moveToRelative(4f, 1.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                close()
                moveToRelative(4f, 6f)
                arcTo(2.75f, 2.75f, 0f, false, true, 12.75f, 10f)
                horizontalLineToRelative(6.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 22f, 12.75f)
                verticalLineToRelative(0.75f)
                horizontalLineTo(10f)
                verticalLineToRelative(-0.75f)
                close()
                moveTo(10f, 15f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(4.25f)
                arcTo(2.75f, 2.75f, 0f, false, true, 19.25f, 22f)
                horizontalLineToRelative(-6.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 10f, 19.25f)
                verticalLineTo(15f)
                close()
            }
        }.build()
        return _CalendarTemplate24!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarTemplate24: ImageVector? = null
