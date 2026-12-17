package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarSettings28: ImageVector
    get() {
        if (_CalendarSettings28 != null) {
            return _CalendarSettings28!!
        }
        _CalendarSettings28 = ImageVector.Builder(
            name = "CalendarSettings28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25f, 9.5f)
                verticalLineToRelative(5f)
                arcTo(7.5f, 7.5f, 0f, false, false, 14.5f, 25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 21.75f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(22f)
                close()
                moveTo(21.75f, 3f)
                curveTo(23.55f, 3f, 25f, 4.46f, 25f, 6.25f)
                verticalLineTo(8f)
                horizontalLineTo(3f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(15.5f)
                close()
                moveTo(16.8f, 16.7f)
                arcToRelative(2f, 2f, 0f, false, true, -1.45f, 2.5f)
                lineToRelative(-1.02f, 0.25f)
                arcToRelative(6.8f, 6.8f, 0f, false, false, 0f, 2.15f)
                lineToRelative(0.98f, 0.23f)
                arcToRelative(2f, 2f, 0f, false, true, 1.45f, 2.52f)
                lineToRelative(-0.32f, 1.1f)
                curveToRelative(0.52f, 0.45f, 1.11f, 0.83f, 1.75f, 1.1f)
                lineToRelative(0.85f, -0.9f)
                arcToRelative(2f, 2f, 0f, false, true, 2.9f, 0f)
                lineToRelative(0.85f, 0.9f)
                arcToRelative(6.2f, 6.2f, 0f, false, false, 1.75f, -1.09f)
                lineToRelative(-0.34f, -1.16f)
                arcToRelative(2f, 2f, 0f, false, true, 1.44f, -2.5f)
                lineToRelative(1.03f, -0.25f)
                arcToRelative(6.8f, 6.8f, 0f, false, false, 0f, -2.15f)
                lineToRelative(-0.99f, -0.23f)
                arcToRelative(2f, 2f, 0f, false, true, -1.45f, -2.51f)
                lineToRelative(0.33f, -1.1f)
                arcToRelative(6.2f, 6.2f, 0f, false, false, -1.75f, -1.1f)
                lineToRelative(-0.85f, 0.88f)
                arcToRelative(2f, 2f, 0f, false, true, -2.9f, 0f)
                lineToRelative(-0.85f, -0.9f)
                arcToRelative(6.2f, 6.2f, 0f, false, false, -1.75f, 1.1f)
                lineToRelative(0.34f, 1.16f)
                close()
                moveToRelative(3.7f, 5.3f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
            }
        }.build()
        return _CalendarSettings28!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarSettings28: ImageVector? = null
