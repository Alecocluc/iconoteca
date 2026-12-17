package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CalendarCheck: ImageVector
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
                moveTo(208f, 32f)
                horizontalLineTo(184f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(8f)
                horizontalLineTo(88f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(8f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 208f, 32f)
                close()
                moveTo(169.66f, 133.66f)
                lineToRelative(-48f, 48f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-24f, -24f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(116f, 164.69f)
                lineToRelative(42.34f, -42.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                close()
                moveTo(48f, 80f)
                verticalLineTo(48f)
                horizontalLineTo(72f)
                verticalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(48f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(48f)
                horizontalLineToRelative(24f)
                verticalLineTo(80f)
                close()
            }
        }.build()
        return _CalendarCheck!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarCheck: ImageVector? = null
