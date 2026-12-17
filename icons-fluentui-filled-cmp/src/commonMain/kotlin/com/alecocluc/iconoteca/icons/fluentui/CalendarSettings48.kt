package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarSettings48: ImageVector
    get() {
        if (_CalendarSettings48 != null) {
            return _CalendarSettings48!!
        }
        _CalendarSettings48 = ImageVector.Builder(
            name = "CalendarSettings48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 12.25f)
                curveTo(6f, 8.8f, 8.8f, 6f, 12.25f, 6f)
                horizontalLineToRelative(23.5f)
                curveTo(39.2f, 6f, 42f, 8.8f, 42f, 12.25f)
                verticalLineTo(14f)
                horizontalLineTo(6f)
                verticalLineToRelative(-1.75f)
                close()
                moveToRelative(0f, 4.25f)
                verticalLineToRelative(19.25f)
                curveTo(6f, 39.2f, 8.8f, 42f, 12.25f, 42f)
                horizontalLineToRelative(11.8f)
                arcTo(13f, 13f, 0f, false, true, 42f, 24.04f)
                verticalLineTo(16.5f)
                horizontalLineTo(5.99f)
                close()
                moveToRelative(22.9f, 13.28f)
                arcToRelative(2f, 2f, 0f, false, true, -1.47f, 2.54f)
                lineToRelative(-3.26f, 0.75f)
                arcToRelative(11.07f, 11.07f, 0f, false, false, -0.04f, 3.6f)
                lineToRelative(3.46f, 0.87f)
                arcToRelative(2f, 2f, 0f, false, true, 1.44f, 2.49f)
                lineToRelative(-1f, 3.48f)
                arcToRelative(11f, 11f, 0f, false, false, 3.08f, 1.78f)
                lineToRelative(2.52f, -2.6f)
                arcToRelative(2f, 2f, 0f, false, true, 2.88f, 0f)
                lineToRelative(2.48f, 2.56f)
                arcToRelative(10.99f, 10.99f, 0f, false, false, 3.1f, -1.84f)
                lineToRelative(-0.98f, -3.2f)
                arcToRelative(2f, 2f, 0f, false, true, 1.46f, -2.53f)
                lineToRelative(3.26f, -0.75f)
                arcToRelative(11.07f, 11.07f, 0f, false, false, 0.04f, -3.6f)
                lineToRelative(-3.46f, -0.87f)
                arcToRelative(2f, 2f, 0f, false, true, -1.44f, -2.49f)
                lineToRelative(1f, -3.48f)
                arcToRelative(10.99f, 10.99f, 0f, false, false, -3.08f, -1.78f)
                lineToRelative(-2.52f, 2.6f)
                arcToRelative(2f, 2f, 0f, false, true, -2.88f, 0f)
                lineToRelative(-2.48f, -2.56f)
                arcToRelative(11f, 11f, 0f, false, false, -3.1f, 1.84f)
                lineToRelative(0.98f, 3.2f)
                close()
                moveTo(35f, 38f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, 6f)
                close()
            }
        }.build()
        return _CalendarSettings48!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarSettings48: ImageVector? = null
