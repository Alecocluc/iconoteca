package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Pentagon: ImageVector
    get() {
        if (_Pentagon != null) {
            return _Pentagon!!
        }
        _Pentagon = ImageVector.Builder(
            name = "Pentagon",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(19.63f, 9.78f)
                lineTo(16.56f, 19f)
                horizontalLineTo(7.44f)
                lineTo(4.37f, 9.78f)
                lineTo(12f, 4.44f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.63f, 9.78f)
                lineTo(16.56f, 19f)
                horizontalLineTo(7.44f)
                lineTo(4.37f, 9.78f)
                lineTo(12f, 4.44f)
                lineToRelative(7.63f, 5.34f)
                close()
                moveTo(2f, 9f)
                lineToRelative(4f, 12f)
                horizontalLineToRelative(12f)
                lineToRelative(4f, -12f)
                lineToRelative(-10f, -7f)
                lineTo(2f, 9f)
                close()
            }
        }.build()
        return _Pentagon!!
    }

@Suppress("ObjectPropertyName")
private var _Pentagon: ImageVector? = null
