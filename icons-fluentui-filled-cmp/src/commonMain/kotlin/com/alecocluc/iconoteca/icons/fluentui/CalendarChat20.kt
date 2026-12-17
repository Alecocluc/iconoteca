package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarChat20: ImageVector
    get() {
        if (_CalendarChat20 != null) {
            return _CalendarChat20!!
        }
        _CalendarChat20 = ImageVector.Builder(
            name = "CalendarChat20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 5.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(17f, 7f)
                horizontalLineTo(3f)
                verticalLineToRelative(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineToRelative(3.92f)
                lineToRelative(0.07f, -0.23f)
                arcTo(5.48f, 5.48f, 0f, false, true, 14.5f, 9f)
                curveToRelative(0.9f, 0f, 1.75f, 0.22f, 2.5f, 0.6f)
                verticalLineTo(7f)
                close()
                moveToRelative(-7f, 7.5f)
                curveToRelative(0f, 0.8f, 0.2f, 1.54f, 0.56f, 2.18f)
                lineToRelative(-0.54f, 1.8f)
                curveToRelative(-0.1f, 0.3f, 0.2f, 0.6f, 0.51f, 0.5f)
                lineToRelative(1.79f, -0.54f)
                arcTo(4.5f, 4.5f, 0f, true, false, 10f, 14.5f)
                close()
                moveToRelative(2.5f, -1.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                close()
                moveToRelative(-0.5f, 2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _CalendarChat20!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarChat20: ImageVector? = null
