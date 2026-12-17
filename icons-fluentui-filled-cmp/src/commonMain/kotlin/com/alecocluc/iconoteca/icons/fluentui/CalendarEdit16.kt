package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarEdit16: ImageVector
    get() {
        if (_CalendarEdit16 != null) {
            return _CalendarEdit16!!
        }
        _CalendarEdit16 = ImageVector.Builder(
            name = "CalendarEdit16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.05f, 11.74f)
                curveToRelative(-0.36f, 0.36f, -0.61f, 0.8f, -0.73f, 1.3f)
                lineToRelative(-0.3f, 1.2f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, 0.73f, 0.74f)
                lineToRelative(1.22f, -0.3f)
                curveToRelative(0.48f, -0.12f, 0.93f, -0.38f, 1.29f, -0.73f)
                lineToRelative(4.28f, -4.29f)
                arcToRelative(1.56f, 1.56f, 0f, false, false, -2.2f, -2.2f)
                lineToRelative(-4.3f, 4.28f)
                close()
                moveTo(14f, 4.5f)
                verticalLineTo(5f)
                horizontalLineTo(2f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                close()
                moveTo(13f, 6f)
                verticalLineToRelative(0.04f)
                curveToRelative(-0.5f, 0.08f, -0.98f, 0.32f, -1.37f, 0.7f)
                lineToRelative(-4.29f, 4.3f)
                arcToRelative(3.78f, 3.78f, 0f, false, false, -1f, 1.75f)
                lineToRelative(-0.3f, 1.2f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(11f)
                close()
                moveTo(6f, 8.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                close()
                moveToRelative(-0.75f, 3.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveToRelative(3.5f, -3.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                close()
            }
        }.build()
        return _CalendarEdit16!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarEdit16: ImageVector? = null
