package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Openmined: ImageVector
    get() {
        if (_Openmined != null) {
            return _Openmined!!
        }
        _Openmined = ImageVector.Builder(
            name = "Openmined",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveToRelative(-0.486f, 0f, -0.972f, 0.242f, -1.25f, 0.725f)
                lineTo(7.082f, 7.082f)
                lineTo(0.725f, 10.75f)
                arcToRelative(1.44f, 1.44f, 0f, false, false, 0f, 2.5f)
                lineToRelative(6.357f, 3.668f)
                lineToRelative(3.668f, 6.357f)
                arcToRelative(1.44f, 1.44f, 0f, false, false, 2.5f, 0f)
                lineToRelative(3.668f, -6.357f)
                lineToRelative(6.357f, -3.668f)
                curveToRelative(0.967f, -0.544f, 0.967f, -1.945f, 0f, -2.5f)
                lineToRelative(-6.357f, -3.668f)
                lineTo(13.25f, 0.725f)
                arcTo(1.429f, 1.429f, 0f, false, false, 12f, 0f)
                close()
                moveToRelative(0.006f, 4.237f)
                lineToRelative(7.757f, 7.769f)
                lineToRelative(-7.769f, 7.757f)
                lineToRelative(-7.757f, -7.757f)
                close()
                moveToRelative(-0.012f, 3.112f)
                lineToRelative(-4.656f, 4.657f)
                lineToRelative(4.656f, 4.656f)
                lineToRelative(4.657f, -4.656f)
                close()
            }
        }.build()
        return _Openmined!!
    }

@Suppress("ObjectPropertyName")
private var _Openmined: ImageVector? = null
