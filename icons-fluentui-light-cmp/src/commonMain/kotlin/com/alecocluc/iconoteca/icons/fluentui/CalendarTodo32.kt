package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.CalendarTodo32: ImageVector
    get() {
        if (_CalendarTodo32 != null) {
            return _CalendarTodo32!!
        }
        _CalendarTodo32 = ImageVector.Builder(
            name = "CalendarTodo32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 28f)
                horizontalLineToRelative(5.97f)
                lineToRelative(1f, 1f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineToRelative(6.97f)
                curveToRelative(-0.3f, -0.28f, -0.64f, -0.5f, -1f, -0.66f)
                verticalLineTo(11f)
                horizontalLineTo(4f)
                verticalLineToRelative(13.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 7.5f, 28f)
                close()
                moveToRelative(0f, -24f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4f, 7.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(24f)
                verticalLineTo(7.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 24.5f, 4f)
                horizontalLineToRelative(-17f)
                close()
                moveToRelative(8.14f, 20.94f)
                curveToRelative(-0.05f, 0.05f, -0.1f, 0.1f, -0.13f, 0.15f)
                lineToRelative(-1.45f, -1.45f)
                arcToRelative(0.2f, 0.2f, 0f, false, true, 0f, -0.28f)
                lineToRelative(1.3f, -1.3f)
                arcToRelative(0.2f, 0.2f, 0f, false, true, 0.28f, 0f)
                lineToRelative(1.44f, 1.44f)
                lineToRelative(-1.44f, 1.44f)
                close()
                moveToRelative(4.15f, 1.85f)
                lineToRelative(-1.15f, 1.15f)
                arcToRelative(0.2f, 0.2f, 0f, false, true, -0.28f, 0f)
                lineToRelative(-1.3f, -1.3f)
                arcToRelative(0.2f, 0.2f, 0f, false, true, 0f, -0.29f)
                lineToRelative(9.3f, -9.3f)
                arcToRelative(0.2f, 0.2f, 0f, false, true, 0.28f, 0f)
                lineToRelative(1.3f, 1.3f)
                arcToRelative(0.2f, 0.2f, 0f, false, true, 0f, 0.3f)
                lineToRelative(-8.14f, 8.14f)
                close()
                moveToRelative(-2.84f, 2.57f)
                arcToRelative(2.19f, 2.19f, 0f, false, false, 3.11f, 0f)
                lineToRelative(9.3f, -9.3f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, 0f, -3.11f)
                lineToRelative(-1.3f, -1.31f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, -3.12f, 0f)
                lineToRelative(-6.44f, 6.44f)
                lineToRelative(-1.44f, -1.44f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, -3.11f, 0f)
                lineToRelative(-1.3f, 1.3f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, 0f, 3.12f)
                lineToRelative(4.3f, 4.3f)
                close()
            }
        }.build()
        return _CalendarTodo32!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarTodo32: ImageVector? = null
