package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.GlobeHemisphereEast: ImageVector
    get() {
        if (_GlobeHemisphereEast != null) {
            return _GlobeHemisphereEast!!
        }
        _GlobeHemisphereEast = ImageVector.Builder(
            name = "GlobeHemisphereEast",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(0f, 24f)
                arcToRelative(83.57f, 83.57f, 0f, false, true, 44f, 12.48f)
                verticalLineToRelative(16f)
                lineTo(151.79f, 96f)
                lineToRelative(-28.47f, 3.85f)
                lineTo(104.62f, 87.6f)
                arcToRelative(20f, 20f, 0f, false, false, -28.07f, 5.28f)
                lineToRelative(-20.94f, 31.3f)
                arcToRelative(19.89f, 19.89f, 0f, false, false, -3.38f, 11f)
                lineToRelative(-0.16f, 28.69f)
                arcTo(84f, 84f, 0f, false, true, 128f, 44f)
                close()
                moveTo(68.41f, 187.14f)
                arcTo(20f, 20f, 0f, false, false, 76f, 171.55f)
                lineToRelative(0.2f, -35f)
                lineToRelative(18.07f, -27f)
                lineToRelative(16.62f, 10.88f)
                arcToRelative(19.92f, 19.92f, 0f, false, false, 14.14f, 3.42f)
                lineToRelative(31.47f, -4.26f)
                arcTo(20f, 20f, 0f, false, false, 169f, 112.79f)
                lineTo(191.16f, 87f)
                arcToRelative(20.15f, 20.15f, 0f, false, false, 4.39f, -8.9f)
                arcToRelative(83.78f, 83.78f, 0f, false, true, 14.12f, 69.48f)
                lineToRelative(-11.34f, -10.37f)
                arcToRelative(20.08f, 20.08f, 0f, false, false, -21.17f, -3.71f)
                lineToRelative(-30.45f, 12.66f)
                arcToRelative(20.1f, 20.1f, 0f, false, false, -12.11f, 15.55f)
                lineToRelative(-2.39f, 16.2f)
                arcToRelative(20f, 20f, 0f, false, false, 14.71f, 22.26f)
                lineToRelative(16f, 4.18f)
                arcToRelative(83.78f, 83.78f, 0f, false, true, -94.47f, -17.24f)
                close()
                moveToRelative(116.77f, 2.32f)
                lineToRelative(-1.63f, -1.63f)
                arcToRelative(20.05f, 20.05f, 0f, false, false, -9.08f, -5.22f)
                lineToRelative(-18f, -4.72f)
                lineTo(158f, 167.48f)
                lineToRelative(26f, -10.81f)
                lineTo(200f, 171.26f)
                arcTo(84.84f, 84.84f, 0f, false, true, 185.18f, 189.46f)
                close()
            }
        }.build()
        return _GlobeHemisphereEast!!
    }

@Suppress("ObjectPropertyName")
private var _GlobeHemisphereEast: ImageVector? = null
