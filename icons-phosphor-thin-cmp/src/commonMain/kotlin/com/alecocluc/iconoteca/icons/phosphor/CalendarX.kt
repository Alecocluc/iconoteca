package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CalendarX: ImageVector
    get() {
        if (_CalendarX != null) {
            return _CalendarX!!
        }
        _CalendarX = ImageVector.Builder(
            name = "CalendarX",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 36f)
                horizontalLineTo(180f)
                verticalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(36f)
                horizontalLineTo(84f)
                verticalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(36f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 36f, 48f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 208f, 36f)
                close()
                moveTo(48f, 44f)
                horizontalLineTo(76f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(44f)
                horizontalLineToRelative(88f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(44f)
                horizontalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(84f)
                horizontalLineTo(44f)
                verticalLineTo(48f)
                arcTo(4f, 4f, 0f, false, true, 48f, 44f)
                close()
                moveTo(208f, 212f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(92f)
                horizontalLineTo(212f)
                verticalLineTo(208f)
                arcTo(4f, 4f, 0f, false, true, 208f, 212f)
                close()
                moveToRelative(-53.17f, -81.17f)
                lineTo(133.66f, 152f)
                lineToRelative(21.17f, 21.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineTo(128f, 157.66f)
                lineToRelative(-21.17f, 21.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineTo(122.34f, 152f)
                lineToRelative(-21.17f, -21.17f)
                arcToRelative(4f, 4f, 0f, true, true, 5.66f, -5.66f)
                lineTo(128f, 146.34f)
                lineToRelative(21.17f, -21.17f)
                arcToRelative(4f, 4f, 0f, true, true, 5.66f, 5.66f)
                close()
            }
        }.build()
        return _CalendarX!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarX: ImageVector? = null
