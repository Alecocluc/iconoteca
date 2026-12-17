package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Knife: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(226.15f, 66.14f)
                lineToRelative(-50.36f, 53.65f)
                lineTo(146.5f, 90.49f)
                lineToRelative(51.37f, -52.63f)
                arcToRelative(20f, 20f, 0f, false, true, 28.28f, 28.28f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(231.81f, 32.19f)
                arcToRelative(28f, 28f, 0f, false, false, -39.67f, 0.07f)
                lineTo(18.27f, 210.6f)
                arcTo(8f, 8f, 0f, false, false, 22.2f, 224f)
                arcToRelative(154.93f, 154.93f, 0f, false, false, 35f, 4f)
                curveToRelative(33.42f, 0f, 66.88f, -10.88f, 98.33f, -32.21f)
                curveToRelative(31.75f, -21.53f, 50.15f, -45.85f, 50.92f, -46.88f)
                arcToRelative(8f, 8f, 0f, false, false, -0.74f, -10.46f)
                lineToRelative(-18.74f, -18.76f)
                lineToRelative(45f, -48f)
                arcTo(28.08f, 28.08f, 0f, false, false, 231.81f, 32.19f)
                close()
                moveTo(189.22f, 144.63f)
                arcToRelative(225.51f, 225.51f, 0f, false, true, -43.11f, 38.18f)
                curveToRelative(-34.47f, 23.25f, -70f, 32.7f, -105.84f, 28.16f)
                lineToRelative(106.3f, -109f)
                close()
                moveTo(220.5f, 60.5f)
                lineToRelative(-0.18f, 0.19f)
                lineToRelative(-44.71f, 47.67f)
                lineTo(157.74f, 90.47f)
                lineToRelative(45.78f, -47f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                close()
            }
        }.build()
        return _Knife!!
    }

@Suppress("ObjectPropertyName")
private var _Knife: ImageVector? = null
