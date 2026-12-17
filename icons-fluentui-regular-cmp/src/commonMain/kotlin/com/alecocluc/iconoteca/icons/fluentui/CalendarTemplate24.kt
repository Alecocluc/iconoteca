package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarTemplate24: ImageVector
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
                moveTo(5.25f, 2f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 5.25f)
                verticalLineToRelative(11.5f)
                curveTo(2f, 18.55f, 3.46f, 20f, 5.25f, 20f)
                horizontalLineToRelative(3.83f)
                curveToRelative(-0.05f, -0.24f, -0.08f, -0.5f, -0.08f, -0.75f)
                verticalLineToRelative(-0.75f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(5.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(9f)
                horizontalLineTo(19f)
                verticalLineTo(5.25f)
                curveTo(19f, 3.45f, 17.54f, 2f, 15.75f, 2f)
                horizontalLineTo(5.25f)
                close()
                moveToRelative(7.5f, 7f)
                horizontalLineToRelative(-6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3f)
                arcToRelative(3.74f, 3.74f, 0f, false, true, 3f, -1.5f)
                close()
                moveToRelative(-6f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-7.5f)
                close()
                moveTo(10f, 12.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 12.75f, 10f)
                horizontalLineToRelative(6.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 22f, 12.75f)
                verticalLineToRelative(6.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 19.25f, 22f)
                horizontalLineToRelative(-6.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 10f, 19.25f)
                verticalLineToRelative(-6.5f)
                close()
                moveTo(11.5f, 15f)
                verticalLineToRelative(4.25f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(6.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(15f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(9f, -1.5f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-6.5f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(0.75f)
                horizontalLineToRelative(9f)
                close()
            }
        }.build()
        return _CalendarTemplate24!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarTemplate24: ImageVector? = null
