package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Leaf: ImageVector
    get() {
        if (_Leaf != null) {
            return _Leaf!!
        }
        _Leaf = ImageVector.Builder(
            name = "Leaf",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(63.81f, 192.19f)
                curveToRelative(-47.89f, -79.81f, 16f, -159.62f, 151.64f, -151.64f)
                curveTo(223.43f, 176.23f, 143.62f, 240.08f, 63.81f, 192.19f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(223.45f, 40.07f)
                arcToRelative(8f, 8f, 0f, false, false, -7.52f, -7.52f)
                curveTo(139.8f, 28.08f, 78.82f, 51f, 52.82f, 94f)
                arcToRelative(87.09f, 87.09f, 0f, false, false, -12.76f, 49f)
                curveToRelative(0.57f, 15.92f, 5.21f, 32f, 13.79f, 47.85f)
                lineToRelative(-19.51f, 19.5f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineToRelative(19.5f, -19.51f)
                curveTo(81f, 210.73f, 97.09f, 215.37f, 113f, 215.94f)
                quadToRelative(1.67f, 0.06f, 3.33f, 0.06f)
                arcTo(86.93f, 86.93f, 0f, false, false, 162f, 203.18f)
                curveTo(205f, 177.18f, 227.93f, 116.21f, 223.45f, 40.07f)
                close()
                moveTo(153.75f, 189.5f)
                curveToRelative(-22.75f, 13.78f, -49.68f, 14f, -76.71f, 0.77f)
                lineToRelative(88.63f, -88.62f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -11.32f)
                lineTo(65.73f, 179f)
                curveToRelative(-13.19f, -27f, -13f, -54f, 0.77f, -76.71f)
                curveToRelative(22.09f, -36.47f, 74.6f, -56.44f, 141.31f, -54.06f)
                curveTo(210.2f, 114.89f, 190.22f, 167.41f, 153.75f, 189.5f)
                close()
            }
        }.build()
        return _Leaf!!
    }

@Suppress("ObjectPropertyName")
private var _Leaf: ImageVector? = null
