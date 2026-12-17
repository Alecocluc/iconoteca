package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Cheese: ImageVector
    get() {
        if (_Cheese != null) {
            return _Cheese!!
        }
        _Cheese = ImageVector.Builder(
            name = "Cheese",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(512f, 240.2f)
                lineToRelative(0f, 15.8f)
                lineToRelative(-512f, 0f)
                curveToRelative(0f, -20f, 10f, -38.7f, 26.6f, -49.8f)
                lineTo(274.9f, 40.7f)
                curveToRelative(8.6f, -5.7f, 18.6f, -8.7f, 28.9f, -8.7f)
                curveToRelative(115f, 0f, 208.2f, 93.2f, 208.2f, 208.2f)
                close()
                moveToRelative(0f, 63.8f)
                lineToRelative(0f, 112f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 480f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineToRelative(0f, -112f)
                lineToRelative(512f, 0f)
                close()
            }
        }.build()
        return _Cheese!!
    }

@Suppress("ObjectPropertyName")
private var _Cheese: ImageVector? = null
