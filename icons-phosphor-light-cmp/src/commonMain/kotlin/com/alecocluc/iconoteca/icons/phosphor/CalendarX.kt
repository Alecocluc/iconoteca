package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CalendarX: ImageVector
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
                moveTo(208f, 34f)
                horizontalLineTo(182f)
                verticalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(34f)
                horizontalLineTo(86f)
                verticalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(34f)
                horizontalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 34f, 48f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 208f, 34f)
                close()
                moveTo(48f, 46f)
                horizontalLineTo(74f)
                verticalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(46f)
                horizontalLineToRelative(84f)
                verticalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(46f)
                horizontalLineToRelative(26f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(82f)
                horizontalLineTo(46f)
                verticalLineTo(48f)
                arcTo(2f, 2f, 0f, false, true, 48f, 46f)
                close()
                moveTo(208f, 210f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(94f)
                horizontalLineTo(210f)
                verticalLineTo(208f)
                arcTo(2f, 2f, 0f, false, true, 208f, 210f)
                close()
                moveToRelative(-51.76f, -77.76f)
                lineTo(136.48f, 152f)
                lineToRelative(19.76f, 19.76f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineTo(128f, 160.48f)
                lineToRelative(-19.76f, 19.76f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineTo(119.52f, 152f)
                lineTo(99.76f, 132.24f)
                arcToRelative(6f, 6f, 0f, true, true, 8.48f, -8.48f)
                lineTo(128f, 143.52f)
                lineToRelative(19.76f, -19.76f)
                arcToRelative(6f, 6f, 0f, true, true, 8.48f, 8.48f)
                close()
            }
        }.build()
        return _CalendarX!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarX: ImageVector? = null
