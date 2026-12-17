package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CalendarCheck: ImageVector
    get() {
        if (_CalendarCheck != null) {
            return _CalendarCheck!!
        }
        _CalendarCheck = ImageVector.Builder(
            name = "CalendarCheck",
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
                moveToRelative(-41.17f, -86.83f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.66f)
                lineToRelative(-48f, 48f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineToRelative(-24f, -24f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineTo(116f, 170.34f)
                lineToRelative(45.17f, -45.17f)
                arcTo(4f, 4f, 0f, false, true, 166.83f, 125.17f)
                close()
            }
        }.build()
        return _CalendarCheck!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarCheck: ImageVector? = null
