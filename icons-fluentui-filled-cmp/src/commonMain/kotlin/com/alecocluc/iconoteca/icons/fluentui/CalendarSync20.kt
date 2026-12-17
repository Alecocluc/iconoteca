package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarSync20: ImageVector
    get() {
        if (_CalendarSync20 != null) {
            return _CalendarSync20!!
        }
        _CalendarSync20 = ImageVector.Builder(
            name = "CalendarSync20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 7f)
                verticalLineToRelative(2.6f)
                arcTo(5.5f, 5.5f, 0f, false, false, 9.6f, 17f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(14f)
                close()
                moveToRelative(-2.5f, -4f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineTo(6f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineToRelative(9f)
                close()
                moveTo(10f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -9f, 0f)
                close()
                moveToRelative(6.5f, -3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(0.47f)
                arcToRelative(1.97f, 1.97f, 0f, false, false, -0.94f, -0.25f)
                arcToRelative(2f, 2f, 0f, false, false, -1.44f, 0.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, -0.71f)
                arcToRelative(3f, 3f, 0f, false, true, 3.62f, -0.48f)
                verticalLineTo(12f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(-0.88f, 5.53f)
                arcToRelative(3f, 3f, 0f, false, true, -2.62f, -0.18f)
                verticalLineTo(17f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-0.47f)
                arcToRelative(1.97f, 1.97f, 0f, false, false, 0.94f, 0.25f)
                arcToRelative(2f, 2f, 0f, false, false, 1.44f, -0.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.71f, 0.71f)
                arcToRelative(3f, 3f, 0f, false, true, -1f, 0.66f)
                close()
            }
        }.build()
        return _CalendarSync20!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarSync20: ImageVector? = null
