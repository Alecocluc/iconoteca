package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarEdit16: ImageVector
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
                moveTo(14f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(1.55f)
                lineToRelative(0.25f, -1f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 11.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(11f)
                verticalLineTo(4.5f)
                close()
                moveTo(4.5f, 3f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(5f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.5f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                close()
                moveToRelative(9.02f, 4f)
                arcToRelative(1.57f, 1.57f, 0f, false, false, -1.18f, 0.45f)
                lineToRelative(-4.3f, 4.3f)
                curveToRelative(-0.34f, 0.34f, -0.59f, 0.77f, -0.71f, 1.25f)
                lineToRelative(-0.01f, 0.03f)
                lineToRelative(-0.3f, 1.21f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, 0.73f, 0.74f)
                lineToRelative(1.22f, -0.3f)
                curveToRelative(0.48f, -0.12f, 0.93f, -0.38f, 1.29f, -0.73f)
                lineToRelative(4.28f, -4.29f)
                arcTo(1.56f, 1.56f, 0f, false, false, 13.52f, 7f)
                close()
                moveTo(6f, 8.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveToRelative(-0.75f, 3.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveToRelative(3.5f, -3.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
            }
        }.build()
        return _CalendarEdit16!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarEdit16: ImageVector? = null
