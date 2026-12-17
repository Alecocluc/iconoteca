package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Flower: ImageVector
    get() {
        if (_Flower != null) {
            return _Flower!!
        }
        _Flower = ImageVector.Builder(
            name = "Flower",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(210.35f, 129.36f)
                curveToRelative(-0.81f, -0.47f, -1.7f, -0.92f, -2.62f, -1.36f)
                curveToRelative(0.92f, -0.44f, 1.81f, -0.89f, 2.62f, -1.36f)
                arcToRelative(40f, 40f, 0f, true, false, -40f, -69.28f)
                curveToRelative(-0.81f, 0.47f, -1.65f, 1f, -2.48f, 1.59f)
                curveToRelative(0.08f, -1f, 0.13f, -2f, 0.13f, -3f)
                arcToRelative(40f, 40f, 0f, false, false, -80f, 0f)
                curveToRelative(0f, 0.94f, 0f, 1.94f, 0.13f, 3f)
                curveToRelative(-0.83f, -0.57f, -1.67f, -1.12f, -2.48f, -1.59f)
                arcToRelative(40f, 40f, 0f, true, false, -40f, 69.28f)
                curveToRelative(0.81f, 0.47f, 1.7f, 0.92f, 2.62f, 1.36f)
                curveToRelative(-0.92f, 0.44f, -1.81f, 0.89f, -2.62f, 1.36f)
                arcToRelative(40f, 40f, 0f, true, false, 40f, 69.28f)
                curveToRelative(0.81f, -0.47f, 1.65f, -1f, 2.48f, -1.59f)
                curveToRelative(-0.08f, 1f, -0.13f, 2f, -0.13f, 2.95f)
                arcToRelative(40f, 40f, 0f, false, false, 80f, 0f)
                curveToRelative(0f, -0.94f, -0.05f, -1.94f, -0.13f, -2.95f)
                curveToRelative(0.83f, 0.57f, 1.67f, 1.12f, 2.48f, 1.59f)
                arcTo(39.79f, 39.79f, 0f, false, false, 190.29f, 204f)
                arcToRelative(40.43f, 40.43f, 0f, false, false, 10.42f, -1.38f)
                arcToRelative(40f, 40f, 0f, false, false, 9.64f, -73.28f)
                close()
                moveTo(128f, 156f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 128f, 156f)
                close()
            }
        }.build()
        return _Flower!!
    }

@Suppress("ObjectPropertyName")
private var _Flower: ImageVector? = null
