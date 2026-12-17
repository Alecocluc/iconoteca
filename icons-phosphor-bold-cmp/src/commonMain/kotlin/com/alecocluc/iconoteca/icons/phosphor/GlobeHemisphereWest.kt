package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.GlobeHemisphereWest: ImageVector
    get() {
        if (_GlobeHemisphereWest != null) {
            return _GlobeHemisphereWest!!
        }
        _GlobeHemisphereWest = ImageVector.Builder(
            name = "GlobeHemisphereWest",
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
                moveToRelative(84f, 108f)
                arcToRelative(83.64f, 83.64f, 0f, false, true, -4.47f, 27f)
                lineTo(167f, 130f)
                arcToRelative(19.65f, 19.65f, 0f, false, false, -7.8f, -2.78f)
                lineToRelative(-22.82f, -3.08f)
                arcTo(20.14f, 20.14f, 0f, false, false, 117.72f, 132f)
                horizontalLineToRelative(-4.07f)
                lineToRelative(-2.71f, -5.6f)
                arcToRelative(19.88f, 19.88f, 0f, false, false, -13.8f, -10.84f)
                lineTo(94.46f, 115f)
                lineToRelative(4f, -7f)
                horizontalLineToRelative(14.39f)
                arcToRelative(20f, 20f, 0f, false, false, 9.66f, -2.49f)
                lineToRelative(12.25f, -6.76f)
                arcToRelative(20.57f, 20.57f, 0f, false, false, 3.74f, -2.68f)
                lineToRelative(26.92f, -24.33f)
                arcTo(20f, 20f, 0f, false, false, 172f, 56.49f)
                arcTo(84f, 84f, 0f, false, true, 212f, 128f)
                close()
                moveTo(140.76f, 45f)
                lineToRelative(6.2f, 11.1f)
                lineTo(122.75f, 78f)
                lineToRelative(-10.93f, 6f)
                horizontalLineTo(96.14f)
                arcTo(20.05f, 20.05f, 0f, false, false, 78.78f, 94.06f)
                lineToRelative(-4.49f, 7.85f)
                lineTo(67.68f, 84.28f)
                lineToRelative(9.91f, -23.42f)
                arcTo(83.91f, 83.91f, 0f, false, true, 140.76f, 45f)
                close()
                moveTo(44f, 128f)
                arcToRelative(83.52f, 83.52f, 0f, false, true, 4.4f, -26.77f)
                lineToRelative(7.74f, 20.65f)
                arcToRelative(19.89f, 19.89f, 0f, false, false, 14.52f, 12.53f)
                lineToRelative(19.53f, 4.2f)
                lineToRelative(3f, 6.1f)
                arcToRelative(20.11f, 20.11f, 0f, false, false, 13.55f, 10.77f)
                lineToRelative(-5f, 11.12f)
                arcToRelative(20f, 20f, 0f, false, false, 3.58f, 21.71f)
                lineToRelative(0.21f, 0.22f)
                lineToRelative(18.16f, 18.7f)
                lineToRelative(-0.89f, 4.59f)
                arcTo(84.09f, 84.09f, 0f, false, true, 44f, 128f)
                close()
                moveToRelative(103.65f, 81.66f)
                arcToRelative(20.11f, 20.11f, 0f, false, false, -5f, -17.3f)
                lineToRelative(-0.21f, -0.22f)
                lineToRelative(-17.72f, -18.25f)
                lineToRelative(11.37f, -25.52f)
                lineToRelative(19f, 2.56f)
                lineToRelative(41.43f, 25.48f)
                arcTo(84.2f, 84.2f, 0f, false, true, 147.65f, 209.66f)
                close()
            }
        }.build()
        return _GlobeHemisphereWest!!
    }

@Suppress("ObjectPropertyName")
private var _GlobeHemisphereWest: ImageVector? = null
