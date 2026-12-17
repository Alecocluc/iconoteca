package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SportsRugby: ImageVector
    get() {
        if (_SportsRugby != null) {
            return _SportsRugby!!
        }
        _SportsRugby = ImageVector.Builder(
            name = "SportsRugby",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.49f, 3.51f)
                curveToRelative(-0.56f, -0.56f, -2.15f, -0.97f, -4.16f, -0.97f)
                curveToRelative(-3.08f, 0f, -7.15f, 0.96f, -9.98f, 3.79f)
                curveToRelative(-4.69f, 4.7f, -4.25f, 12.74f, -2.84f, 14.16f)
                curveToRelative(0.56f, 0.56f, 2.15f, 0.97f, 4.16f, 0.97f)
                curveToRelative(3.08f, 0f, 7.15f, -0.96f, 9.98f, -3.79f)
                curveToRelative(4.69f, -4.7f, 4.25f, -12.74f, 2.84f, -14.16f)
                close()
                moveTo(7.76f, 7.76f)
                curveToRelative(2.64f, -2.64f, 6.35f, -3.12f, 8.03f, -3.19f)
                curveToRelative(-2.05f, 0.94f, -4.46f, 2.45f, -6.61f, 4.61f)
                arcToRelative(23.206f, 23.206f, 0f, false, false, -4.61f, 6.63f)
                curveToRelative(0.09f, -2.48f, 0.87f, -5.74f, 3.19f, -8.05f)
                close()
                moveToRelative(8.48f, 8.48f)
                curveToRelative(-2.64f, 2.64f, -6.35f, 3.12f, -8.03f, 3.19f)
                curveToRelative(2.05f, -0.94f, 4.46f, -2.45f, 6.61f, -4.61f)
                curveToRelative(2.16f, -2.16f, 3.67f, -4.58f, 4.62f, -6.63f)
                curveToRelative(-0.1f, 2.48f, -0.88f, 5.74f, -3.2f, 8.05f)
                close()
            }
        }.build()
        return _SportsRugby!!
    }

@Suppress("ObjectPropertyName")
private var _SportsRugby: ImageVector? = null
