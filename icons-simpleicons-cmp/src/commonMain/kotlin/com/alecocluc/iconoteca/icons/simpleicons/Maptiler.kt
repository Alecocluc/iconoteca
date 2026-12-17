package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Maptiler: ImageVector
    get() {
        if (_Maptiler != null) {
            return _Maptiler!!
        }
        _Maptiler = ImageVector.Builder(
            name = "Maptiler",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(7.794f, 1.655f)
                lineToRelative(4.188f, 4.188f)
                lineToRelative(4.204f, -4.204f)
                arcTo(6.13f, 6.13f, 0f, false, false, 12f, 0f)
                arcToRelative(6.136f, 6.136f, 0f, false, false, -4.204f, 1.655f)
                close()
                moveTo(3.25f, 6.197f)
                lineTo(7.455f, 1.99f)
                lineToRelative(4.19f, 4.19f)
                lineToRelative(-4.206f, 4.207f)
                close()
                moveToRelative(-0.315f, 8.697f)
                lineToRelative(4.168f, -4.168f)
                lineToRelative(-2.889f, -2.89f)
                lineToRelative(-1.298f, -1.299f)
                arcToRelative(6.19f, 6.19f, 0f, false, false, 0.02f, 8.357f)
                close()
                moveToRelative(14.728f, -5.64f)
                lineToRelative(3.073f, -3.073f)
                lineToRelative(-4.208f, -4.207f)
                lineToRelative(-4.207f, 4.207f)
                lineToRelative(4.207f, 4.206f)
                close()
                moveToRelative(-6.015f, 6.013f)
                lineTo(7.44f, 11.061f)
                lineToRelative(-4.172f, 4.172f)
                lineToRelative(4.206f, 4.208f)
                close()
                moveToRelative(5.216f, -4.543f)
                lineToRelative(4.185f, 4.185f)
                arcToRelative(6.18f, 6.18f, 0f, false, false, 0.02f, -8.387f)
                lineToRelative(-4.205f, 4.202f)
                close()
                moveToRelative(-2.448f, 6.639f)
                lineToRelative(2.093f, 2.092f)
                lineToRelative(4.207f, -4.206f)
                lineToRelative(-4.188f, -4.188f)
                lineToRelative(-4.207f, 4.206f)
                close()
                moveTo(11.968f, 24f)
                arcToRelative(3007.16f, 3007.16f, 0f, false, false, 4.2f, -4.208f)
                lineToRelative(-4.187f, -4.188f)
                lineToRelative(-4.17f, 4.174f)
                curveToRelative(1.386f, 1.407f, 2.773f, 2.813f, 4.157f, 4.222f)
                close()
            }
        }.build()
        return _Maptiler!!
    }

@Suppress("ObjectPropertyName")
private var _Maptiler: ImageVector? = null
