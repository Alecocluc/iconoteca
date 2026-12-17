package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SportsVolleyball: ImageVector
    get() {
        if (_SportsVolleyball != null) {
            return _SportsVolleyball!!
        }
        _SportsVolleyball = ImageVector.Builder(
            name = "SportsVolleyball",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 4.01f)
                curveTo(3.58f, 5.84f, 2f, 8.73f, 2f, 12f)
                curveToRelative(0f, 1.46f, 0.32f, 2.85f, 0.89f, 4.11f)
                lineTo(6f, 14.31f)
                verticalLineTo(4.01f)
                close()
                moveToRelative(5f, 7.41f)
                verticalLineTo(2.05f)
                curveToRelative(-1.06f, 0.11f, -2.07f, 0.38f, -3f, 0.79f)
                verticalLineToRelative(10.32f)
                lineToRelative(3f, -1.74f)
                close()
                moveToRelative(1f, 1.73f)
                lineToRelative(-8.11f, 4.68f)
                curveToRelative(0.61f, 0.84f, 1.34f, 1.59f, 2.18f, 2.2f)
                lineTo(15f, 14.89f)
                lineToRelative(-3f, -1.74f)
                close()
                moveToRelative(1f, -5.19f)
                verticalLineToRelative(3.46f)
                lineToRelative(8.11f, 4.68f)
                curveToRelative(0.42f, -0.93f, 0.7f, -1.93f, 0.82f, -2.98f)
                lineTo(13f, 7.96f)
                close()
                moveTo(8.07f, 21.2f)
                curveToRelative(1.21f, 0.51f, 2.53f, 0.8f, 3.93f, 0.8f)
                curveToRelative(3.34f, 0f, 6.29f, -1.65f, 8.11f, -4.16f)
                lineTo(17f, 16.04f)
                lineTo(8.07f, 21.2f)
                close()
                moveToRelative(13.85f, -10.39f)
                curveToRelative(-0.55f, -4.63f, -4.26f, -8.3f, -8.92f, -8.76f)
                verticalLineToRelative(3.6f)
                lineToRelative(8.92f, 5.16f)
                close()
            }
        }.build()
        return _SportsVolleyball!!
    }

@Suppress("ObjectPropertyName")
private var _SportsVolleyball: ImageVector? = null
