package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Cubes: ImageVector
    get() {
        if (_Cubes != null) {
            return _Cubes!!
        }
        _Cubes = ImageVector.Builder(
            name = "Cubes",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(284f, -1.3f)
                curveToRelative(-17.3f, -10f, -38.7f, -10f, -56f, 0f)
                lineTo(143.8f, 47.3f)
                curveToRelative(-17.3f, 10f, -28f, 28.5f, -28f, 48.5f)
                lineToRelative(0f, 101.9f)
                lineToRelative(-88.3f, 51f)
                curveToRelative(-17.3f, 10f, -28f, 28.5f, -28f, 48.5f)
                lineToRelative(0f, 97.3f)
                curveToRelative(0f, 20f, 10.7f, 38.5f, 28f, 48.5f)
                lineToRelative(84.3f, 48.6f)
                curveToRelative(17.3f, 10f, 38.7f, 10f, 56f, 0f)
                lineToRelative(88.3f, -51f)
                lineToRelative(88.3f, 51f)
                curveToRelative(17.3f, 10f, 38.7f, 10f, 56f, 0f)
                lineTo(484.5f, 443f)
                curveToRelative(17.3f, -10f, 28f, -28.5f, 28f, -48.5f)
                lineToRelative(0f, -97.3f)
                curveToRelative(0f, -20f, -10.7f, -38.5f, -28f, -48.5f)
                lineToRelative(-88.3f, -51f)
                lineToRelative(0f, -101.9f)
                curveToRelative(0f, -20f, -10.7f, -38.5f, -28f, -48.5f)
                lineTo(284f, -1.3f)
                close()
                moveTo(232f, 292.6f)
                lineToRelative(0f, 106.5f)
                lineToRelative(-88.3f, 51f)
                curveToRelative(-1.2f, 0.7f, -2.6f, 1.1f, -4f, 1.1f)
                lineToRelative(0f, -105.3f)
                lineToRelative(92.3f, -53.3f)
                close()
                moveToRelative(231.4f, 0.6f)
                curveToRelative(0.7f, 1.2f, 1.1f, 2.6f, 1.1f, 4f)
                lineToRelative(0f, 97.3f)
                curveToRelative(0f, 2.9f, -1.5f, 5.5f, -4f, 6.9f)
                lineToRelative(-84.3f, 48.6f)
                curveToRelative(-1.2f, 0.7f, -2.6f, 1.1f, -4f, 1.1f)
                lineToRelative(0f, -105.3f)
                lineToRelative(91.2f, -52.6f)
                close()
                moveTo(348.3f, 95.8f)
                lineToRelative(0f, 101.9f)
                lineToRelative(-92.3f, 53.3f)
                lineToRelative(0f, -106.5f)
                lineToRelative(91.2f, -52.6f)
                curveToRelative(0.7f, 1.2f, 1.1f, 2.6f, 1.1f, 4f)
                close()
            }
        }.build()
        return _Cubes!!
    }

@Suppress("ObjectPropertyName")
private var _Cubes: ImageVector? = null
