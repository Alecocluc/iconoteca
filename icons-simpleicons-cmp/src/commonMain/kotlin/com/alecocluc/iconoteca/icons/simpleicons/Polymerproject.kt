package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Polymerproject: ImageVector
    get() {
        if (_Polymerproject != null) {
            return _Polymerproject!!
        }
        _Polymerproject = ImageVector.Builder(
            name = "Polymerproject",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.4f, 3.686f)
                lineTo(7.2f, 16.16f)
                lineTo(4.8f, 12f)
                lineToRelative(4.8f, -8.314f)
                horizontalLineTo(4.8f)
                lineTo(0f, 12f)
                lineToRelative(2.4f, 4.159f)
                lineToRelative(2.4f, 4.155f)
                horizontalLineToRelative(4.8f)
                lineToRelative(7.2f, -12.469f)
                lineTo(19.2f, 12f)
                lineToRelative(-4.8f, 8.314f)
                horizontalLineToRelative(4.8f)
                lineToRelative(2.4f, -4.155f)
                lineTo(24f, 12f)
                lineToRelative(-2.4f, -4.155f)
                lineToRelative(-2.4f, -4.159f)
                close()
            }
        }.build()
        return _Polymerproject!!
    }

@Suppress("ObjectPropertyName")
private var _Polymerproject: ImageVector? = null
