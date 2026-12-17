package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.LineAxis: ImageVector
    get() {
        if (_LineAxis != null) {
            return _LineAxis!!
        }
        _LineAxis = ImageVector.Builder(
            name = "LineAxis",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(22f, 7.43f)
                lineToRelative(-1.41f, -1.41f)
                lineToRelative(-4.03f, 4.53f)
                lineTo(9.5f, 4f)
                lineTo(2f, 11.51f)
                lineToRelative(1.5f, 1.5f)
                lineToRelative(6.14f, -6.15f)
                lineToRelative(5.59f, 5.18f)
                lineToRelative(-1.73f, 1.95f)
                lineToRelative(-4f, -4f)
                lineTo(2f, 17.5f)
                lineTo(3.5f, 19f)
                lineToRelative(6f, -6.01f)
                lineToRelative(4f, 4f)
                lineToRelative(3.19f, -3.59f)
                lineToRelative(3.9f, 3.61f)
                lineTo(22f, 15.6f)
                lineToRelative(-3.98f, -3.7f)
                close()
            }
        }.build()
        return _LineAxis!!
    }

@Suppress("ObjectPropertyName")
private var _LineAxis: ImageVector? = null
