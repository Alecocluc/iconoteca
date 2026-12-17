package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.DirectionsOff: ImageVector
    get() {
        if (_DirectionsOff != null) {
            return _DirectionsOff!!
        }
        _DirectionsOff = ImageVector.Builder(
            name = "DirectionsOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(13f, 7.5f)
                lineToRelative(3.5f, 3.5f)
                lineToRelative(-1.33f, 1.34f)
                lineToRelative(3.45f, 3.45f)
                lineTo(22.41f, 12f)
                lineTo(12.01f, 1.58f)
                lineToRelative(-3.8f, 3.8f)
                lineTo(13f, 10.17f)
                close()
                moveTo(1.39f, 4.22f)
                lineToRelative(3.99f, 3.99f)
                lineTo(1.59f, 12f)
                lineToRelative(10.42f, 10.4f)
                lineToRelative(3.79f, -3.79f)
                lineToRelative(3.99f, 3.99f)
                lineToRelative(1.41f, -1.41f)
                lineTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                close()
                moveToRelative(8.6f, 8.6f)
                verticalLineTo(15f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-4.18f)
                lineToRelative(2f, 2f)
                close()
            }
        }.build()
        return _DirectionsOff!!
    }

@Suppress("ObjectPropertyName")
private var _DirectionsOff: ImageVector? = null
