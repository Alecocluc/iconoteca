package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Aframe: ImageVector
    get() {
        if (_Aframe != null) {
            return _Aframe!!
        }
        _Aframe = ImageVector.Builder(
            name = "Aframe",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.37f, 17.07f)
                horizontalLineTo(6.57f)
                lineTo(4.24f, 24f)
                horizontalLineTo(3.01f)
                lineToRelative(8.23f, -24f)
                horizontalLineToRelative(1.52f)
                lineToRelative(8.23f, 24f)
                horizontalLineToRelative(-1.3f)
                close()
                moveToRelative(-0.39f, -1.13f)
                lineToRelative(-5f, -14.96f)
                lineToRelative(-5.03f, 14.98f)
                horizontalLineToRelative(10.03f)
                close()
            }
        }.build()
        return _Aframe!!
    }

@Suppress("ObjectPropertyName")
private var _Aframe: ImageVector? = null
