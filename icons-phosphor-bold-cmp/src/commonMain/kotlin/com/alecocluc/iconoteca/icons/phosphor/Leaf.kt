package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Leaf: ImageVector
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
            ) {
                moveTo(227.42f, 39.86f)
                arcToRelative(12f, 12f, 0f, false, false, -11.28f, -11.28f)
                curveToRelative(-39.6f, -2.33f, -74.59f, 2.34f, -104f, 13.87f)
                curveTo(84f, 53.48f, 62.31f, 70.58f, 49.39f, 91.9f)
                curveToRelative(-17.62f, 29.11f, -17.66f, 64.45f, -0.45f, 98.19f)
                lineTo(31.51f, 207.52f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                lineToRelative(17.43f, -17.43f)
                curveToRelative(16.74f, 8.54f, 33.88f, 12.85f, 50.45f, 12.85f)
                arcToRelative(91.31f, 91.31f, 0f, false, false, 47.74f, -13.3f)
                curveToRelative(21.32f, -12.92f, 38.42f, -34.62f, 49.45f, -62.75f)
                curveTo(225.08f, 114.46f, 229.75f, 79.46f, 227.42f, 39.86f)
                close()
                moveTo(151.66f, 186.08f)
                curveTo(131.57f, 198.25f, 108f, 199.17f, 83.94f, 189f)
                lineToRelative(84.54f, -84.54f)
                arcToRelative(12f, 12f, 0f, true, false, -17f, -17f)
                lineTo(67f, 172.06f)
                curveToRelative(-10.14f, -24f, -9.22f, -47.63f, 3f, -67.72f)
                curveToRelative(20.91f, -34.53f, 70.54f, -53.72f, 134f, -52.25f)
                curveTo(205.38f, 115.53f, 186.19f, 165.17f, 151.66f, 186.08f)
                close()
            }
        }.build()
        return _Leaf!!
    }

@Suppress("ObjectPropertyName")
private var _Leaf: ImageVector? = null
