package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.RestaurantMenu: ImageVector
    get() {
        if (_RestaurantMenu != null) {
            return _RestaurantMenu!!
        }
        _RestaurantMenu = ImageVector.Builder(
            name = "RestaurantMenu",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(8.1f, 13.34f)
                lineToRelative(2.83f, -2.83f)
                lineToRelative(-6.19f, -6.18f)
                curveToRelative(-0.48f, -0.48f, -1.31f, -0.35f, -1.61f, 0.27f)
                curveToRelative(-0.71f, 1.49f, -0.45f, 3.32f, 0.78f, 4.56f)
                lineToRelative(4.19f, 4.18f)
                close()
                moveToRelative(6.78f, -1.81f)
                curveToRelative(1.53f, 0.71f, 3.68f, 0.21f, 5.27f, -1.38f)
                curveToRelative(1.91f, -1.91f, 2.28f, -4.65f, 0.81f, -6.12f)
                curveToRelative(-1.46f, -1.46f, -4.2f, -1.1f, -6.12f, 0.81f)
                curveToRelative(-1.59f, 1.59f, -2.09f, 3.74f, -1.38f, 5.27f)
                lineTo(4.4f, 19.17f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, 1.41f)
                lineTo(12f, 14.41f)
                lineToRelative(6.18f, 6.18f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(13.41f, 13f)
                lineToRelative(1.47f, -1.47f)
                close()
            }
        }.build()
        return _RestaurantMenu!!
    }

@Suppress("ObjectPropertyName")
private var _RestaurantMenu: ImageVector? = null
