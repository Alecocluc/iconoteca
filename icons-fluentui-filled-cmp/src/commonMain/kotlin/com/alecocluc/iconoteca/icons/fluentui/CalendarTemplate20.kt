package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarTemplate20: ImageVector
    get() {
        if (_CalendarTemplate20 != null) {
            return _CalendarTemplate20!!
        }
        _CalendarTemplate20 = ImageVector.Builder(
            name = "CalendarTemplate20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 2f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(2.04f)
                arcToRelative(3.53f, 3.53f, 0f, false, true, -0.04f, -0.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.98f, 0.4f, -1.86f, 1.05f, -2.5f)
                horizontalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(10f)
                curveToRelative(0.17f, 0f, 0.34f, 0.01f, 0.5f, 0.04f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(5f)
                close()
                moveToRelative(0f, 3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(3f, 5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 10.5f, 8f)
                horizontalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(0.5f)
                horizontalLineTo(8f)
                verticalLineToRelative(-0.5f)
                close()
                moveToRelative(0f, 5f)
                verticalLineTo(12f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(3.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 8f, 15.5f)
                close()
            }
        }.build()
        return _CalendarTemplate20!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarTemplate20: ImageVector? = null
