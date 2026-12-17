package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarToday16: ImageVector
    get() {
        if (_CalendarToday16 != null) {
            return _CalendarToday16!!
        }
        _CalendarToday16 = ImageVector.Builder(
            name = "CalendarToday16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 11.5f)
                verticalLineTo(6f)
                horizontalLineTo(2f)
                verticalLineToRelative(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1.25f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.96f, -2.65f)
                lineToRelative(1.27f, -1.06f)
                arcTo(1.75f, 1.75f, 0f, false, true, 8f, 6f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 1.19f, 3.04f)
                lineToRelative(1.27f, 1.06f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.96f, 2.65f)
                verticalLineTo(14f)
                horizontalLineToRelative(2f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                close()
                moveToRelative(0f, -7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-0.5f)
                close()
                moveToRelative(-6f, 4f)
                arcTo(0.75f, 0.75f, 0f, true, false, 8f, 7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.04f, 0f)
                lineToRelative(-0.13f, 0.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, 0.09f)
                lineToRelative(-1.5f, 1.25f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.64f, 0.76f)
                lineToRelative(0.68f, -0.56f)
                verticalLineToRelative(3.43f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-3.43f)
                lineToRelative(0.68f, 0.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.41f, 0.11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.23f, -0.87f)
                lineToRelative(-1.5f, -1.25f)
                arcTo(0.5f, 0.5f, 0f, false, false, 8f, 9.5f)
                close()
            }
        }.build()
        return _CalendarToday16!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarToday16: ImageVector? = null
