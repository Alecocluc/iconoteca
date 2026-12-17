package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Hexagon: ImageVector
    get() {
        if (_Hexagon != null) {
            return _Hexagon!!
        }
        _Hexagon = ImageVector.Builder(
            name = "Hexagon",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(16.05f, 19f)
                horizontalLineToRelative(-8.1f)
                lineToRelative(-4.04f, -7f)
                lineToRelative(4.04f, -7f)
                horizontalLineToRelative(8.1f)
                lineToRelative(4.04f, 7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.2f, 3f)
                horizontalLineTo(6.8f)
                lineToRelative(-5.2f, 9f)
                lineToRelative(5.2f, 9f)
                horizontalLineToRelative(10.4f)
                lineToRelative(5.2f, -9f)
                lineToRelative(-5.2f, -9f)
                close()
                moveToRelative(-1.15f, 16f)
                horizontalLineToRelative(-8.1f)
                lineToRelative(-4.04f, -7f)
                lineToRelative(4.04f, -7f)
                horizontalLineToRelative(8.09f)
                lineToRelative(4.04f, 7f)
                lineToRelative(-4.03f, 7f)
                close()
            }
        }.build()
        return _Hexagon!!
    }

@Suppress("ObjectPropertyName")
private var _Hexagon: ImageVector? = null
