package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Rsvp: ImageVector
    get() {
        if (_Rsvp != null) {
            return _Rsvp!!
        }
        _Rsvp = ImageVector.Builder(
            name = "Rsvp",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 9f)
                horizontalLineToRelative(1.5f)
                lineToRelative(-1.75f, 6f)
                horizontalLineToRelative(-1.5f)
                lineTo(12.5f, 9f)
                horizontalLineTo(14f)
                lineToRelative(1f, 3.43f)
                lineTo(16f, 9f)
                close()
                moveTo(5.14f, 13f)
                lineTo(6f, 15f)
                horizontalLineTo(4.5f)
                lineToRelative(-0.85f, -2f)
                horizontalLineTo(2.5f)
                verticalLineToRelative(2f)
                horizontalLineTo(1f)
                verticalLineTo(9f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-0.86f)
                close()
                moveToRelative(-0.64f, -2.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1f)
                close()
                moveTo(23f, 13f)
                horizontalLineToRelative(-3.5f)
                verticalLineToRelative(2f)
                horizontalLineTo(18f)
                verticalLineTo(9f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(-1.5f, -2.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1f)
                close()
                moveTo(11.5f, 9f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(0.75f)
                horizontalLineToRelative(3f)
                verticalLineTo(15f)
                horizontalLineTo(7f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-0.75f)
                horizontalLineTo(7f)
                verticalLineTo(9f)
                horizontalLineToRelative(4.5f)
                close()
            }
        }.build()
        return _Rsvp!!
    }

@Suppress("ObjectPropertyName")
private var _Rsvp: ImageVector? = null
