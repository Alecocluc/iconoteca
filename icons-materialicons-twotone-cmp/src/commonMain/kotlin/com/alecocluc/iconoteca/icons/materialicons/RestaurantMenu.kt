package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.RestaurantMenu: ImageVector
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
                lineTo(3.91f, 3.5f)
                arcToRelative(4.008f, 4.008f, 0f, false, false, 0f, 5.66f)
                lineToRelative(4.19f, 4.18f)
                close()
                moveToRelative(12.05f, -3.19f)
                curveToRelative(1.91f, -1.91f, 2.28f, -4.65f, 0.81f, -6.12f)
                curveToRelative(-1.46f, -1.46f, -4.2f, -1.1f, -6.12f, 0.81f)
                curveToRelative(-1.59f, 1.59f, -2.09f, 3.74f, -1.38f, 5.27f)
                lineTo(3.7f, 19.87f)
                lineToRelative(1.41f, 1.41f)
                lineTo(12f, 14.41f)
                lineToRelative(6.88f, 6.88f)
                lineToRelative(1.41f, -1.41f)
                lineTo(13.41f, 13f)
                lineToRelative(1.47f, -1.47f)
                curveToRelative(1.53f, 0.71f, 3.68f, 0.21f, 5.27f, -1.38f)
                close()
            }
        }.build()
        return _RestaurantMenu!!
    }

@Suppress("ObjectPropertyName")
private var _RestaurantMenu: ImageVector? = null
