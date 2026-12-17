package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Knife: ImageVector
    get() {
        if (_Knife != null) {
            return _Knife!!
        }
        _Knife = ImageVector.Builder(
            name = "Knife",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230.4f, 33.6f)
                arcToRelative(26f, 26f, 0f, false, false, -36.83f, 0.06f)
                lineTo(19.71f, 212f)
                arcToRelative(6f, 6f, 0f, false, false, 2.94f, 10.05f)
                arcTo(153.08f, 153.08f, 0f, false, false, 57.15f, 226f)
                curveToRelative(33f, 0f, 66.11f, -10.76f, 97.22f, -31.86f)
                curveToRelative(31.47f, -21.35f, 49.68f, -45.41f, 50.44f, -46.42f)
                arcToRelative(6f, 6f, 0f, false, false, -0.56f, -7.85f)
                lineToRelative(-20.11f, -20.14f)
                lineToRelative(46.33f, -49.39f)
                arcTo(26.09f, 26.09f, 0f, false, false, 230.4f, 33.6f)
                close()
                moveTo(191.94f, 144.53f)
                arcToRelative(226.59f, 226.59f, 0f, false, true, -44.61f, 39.87f)
                curveToRelative(-36.18f, 24.45f, -73.55f, 33.84f, -111.26f, 28f)
                lineTo(146.55f, 99.09f)
                close()
                moveToRelative(30f, -82.61f)
                lineToRelative(-0.13f, 0.14f)
                lineToRelative(-46.13f, 49.18f)
                lineTo(154.93f, 90.49f)
                lineTo(202.11f, 42.1f)
                arcToRelative(14f, 14f, 0f, false, true, 19.8f, 19.82f)
                close()
            }
        }.build()
        return _Knife!!
    }

@Suppress("ObjectPropertyName")
private var _Knife: ImageVector? = null
