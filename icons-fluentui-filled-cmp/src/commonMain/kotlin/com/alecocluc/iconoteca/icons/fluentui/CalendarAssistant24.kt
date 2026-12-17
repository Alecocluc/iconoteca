package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarAssistant24: ImageVector
    get() {
        if (_CalendarAssistant24 != null) {
            return _CalendarAssistant24!!
        }
        _CalendarAssistant24 = ImageVector.Builder(
            name = "CalendarAssistant24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 8.5f)
                verticalLineToRelative(3.52f)
                arcTo(6.5f, 6.5f, 0f, false, false, 12.02f, 21f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(18f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.75f, 3f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineTo(7f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.75f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 23f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, -11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, 11f)
                close()
                moveToRelative(-0.4f, -9f)
                horizontalLineToRelative(1.43f)
                curveToRelative(0.35f, 0f, 0.59f, 0.35f, 0.47f, 0.68f)
                lineTo(18.5f, 16f)
                horizontalLineToRelative(0.63f)
                curveToRelative(0.38f, 0f, 0.6f, 0.41f, 0.4f, 0.73f)
                lineToRelative(-2.63f, 4.03f)
                arcToRelative(0.52f, 0.52f, 0f, false, true, -0.92f, -0.44f)
                lineToRelative(0.77f, -2.32f)
                horizontalLineToRelative(-0.78f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.47f, -0.68f)
                lineToRelative(1.13f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.47f, -0.32f)
                close()
            }
        }.build()
        return _CalendarAssistant24!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarAssistant24: ImageVector? = null
