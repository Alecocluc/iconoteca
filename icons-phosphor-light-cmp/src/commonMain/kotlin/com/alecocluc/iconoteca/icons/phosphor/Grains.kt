package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Grains: ImageVector
    get() {
        if (_Grains != null) {
            return _Grains!!
        }
        _Grains = ImageVector.Builder(
            name = "Grains",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 58f)
                arcToRelative(85.48f, 85.48f, 0f, false, false, -32.84f, 6.53f)
                curveTo(161.45f, 34.31f, 132f, 19.3f, 130.68f, 18.63f)
                arcToRelative(6f, 6f, 0f, false, false, -5.36f, 0f)
                curveToRelative(-1.33f, 0.67f, -30.77f, 15.68f, -44.48f, 45.9f)
                arcTo(85.51f, 85.51f, 0f, false, false, 48f, 58f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(80f)
                arcToRelative(86f, 86f, 0f, false, false, 172f, 0f)
                verticalLineTo(64f)
                arcTo(6f, 6f, 0f, false, false, 208f, 58f)
                close()
                moveTo(122f, 217.76f)
                arcTo(74.1f, 74.1f, 0f, false, true, 54f, 144f)
                verticalLineTo(126.24f)
                arcTo(74.1f, 74.1f, 0f, false, true, 122f, 200f)
                close()
                moveToRelative(0f, -61.51f)
                arcToRelative(86.1f, 86.1f, 0f, false, false, -68f, -42f)
                verticalLineToRelative(-44f)
                arcTo(74.11f, 74.11f, 0f, false, true, 122f, 144f)
                close()
                moveTo(91.58f, 69.91f)
                curveToRelative(9.66f, -21.6f, 29.27f, -34.78f, 36.42f, -39f)
                curveToRelative(7.16f, 4.25f, 26.76f, 17.43f, 36.41f, 39f)
                arcTo(86.5f, 86.5f, 0f, false, false, 128f, 112.5f)
                arcTo(86.47f, 86.47f, 0f, false, false, 91.58f, 69.91f)
                close()
                moveTo(202f, 144f)
                arcToRelative(74.1f, 74.1f, 0f, false, true, -68f, 73.76f)
                verticalLineTo(200f)
                arcToRelative(74.1f, 74.1f, 0f, false, true, 68f, -73.76f)
                close()
                moveToRelative(0f, -29.77f)
                arcToRelative(86.1f, 86.1f, 0f, false, false, -68f, 42f)
                verticalLineTo(144f)
                arcToRelative(74.11f, 74.11f, 0f, false, true, 68f, -73.76f)
                close()
            }
        }.build()
        return _Grains!!
    }

@Suppress("ObjectPropertyName")
private var _Grains: ImageVector? = null
