package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarEdit20: ImageVector
    get() {
        if (_CalendarEdit20 != null) {
            return _CalendarEdit20!!
        }
        _CalendarEdit20 = ImageVector.Builder(
            name = "CalendarEdit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 9f)
                curveToRelative(-0.7f, 0.03f, -1.37f, 0.31f, -1.9f, 0.84f)
                lineToRelative(-4.83f, 4.83f)
                curveToRelative(-0.4f, 0.4f, -0.7f, 0.92f, -0.84f, 1.48f)
                lineToRelative(-0.21f, 0.85f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(2f)
                close()
                moveTo(7f, 11f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(-1f, 2f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                close()
                moveToRelative(4f, -2f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(-1f, 2f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                close()
                moveToRelative(4f, -2f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(4f, -5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 5.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(-0.5f)
                close()
                moveToRelative(-1.2f, 5.05f)
                lineToRelative(-4.82f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, -0.58f, 1.02f)
                lineToRelative(-0.37f, 1.5f)
                arcToRelative(0.89f, 0.89f, 0f, false, false, 1.08f, 1.07f)
                lineToRelative(1.5f, -0.37f)
                curveToRelative(0.38f, -0.1f, 0.73f, -0.3f, 1.01f, -0.58f)
                lineToRelative(4.83f, -4.83f)
                arcToRelative(1.87f, 1.87f, 0f, false, false, -2.64f, -2.64f)
                close()
            }
        }.build()
        return _CalendarEdit20!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarEdit20: ImageVector? = null
