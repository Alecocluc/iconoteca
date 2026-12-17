package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Filled.Leaf: ImageVector
    get() {
        if (_Leaf != null) {
            return _Leaf!!
        }
        _Leaf = ImageVector.Builder(
            name = "Leaf",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.055f, 14.328f)
                lineToRelative(-0.018f, -0.168f)
                lineToRelative(-0.004f, -0.043f)
                arcToRelative(11f, 11f, 0f, false, true, -0.047f, -1.12f)
                curveToRelative(0.018f, -6.29f, 4.29f, -9.997f, 13f, -9.997f)
                horizontalLineToRelative(4.014f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                lineToRelative(-0.002f, 2.057f)
                curveToRelative(-0.498f, 8.701f, -4.74f, 12.943f, -11.998f, 12.943f)
                horizontalLineToRelative(-2.631f)
                arcToRelative(16f, 16f, 0f, false, false, -0.375f, 2.11f)
                arcToRelative(1f, 1f, 0f, true, true, -1.988f, -0.22f)
                quadToRelative(0.174f, -1.568f, 0.58f, -2.947f)
                lineToRelative(-0.118f, -0.146f)
                lineToRelative(-0.208f, -0.28f)
                lineToRelative(-0.157f, -0.229f)
                lineToRelative(-0.182f, -0.293f)
                lineToRelative(-0.098f, -0.171f)
                lineToRelative(-0.065f, -0.122f)
                arcToRelative(6f, 6f, 0f, false, true, -0.397f, -0.941f)
                lineToRelative(-0.072f, -0.237f)
                lineToRelative(-0.085f, -0.327f)
                lineToRelative(-0.057f, -0.268f)
                lineToRelative(-0.043f, -0.242f)
                close()
                moveToRelative(8.539f, -4.242f)
                curveToRelative(-2.845f, 1.265f, -4.854f, 3.13f, -6.108f, 5.583f)
                quadToRelative(0.098f, 0.2f, 0.218f, 0.4f)
                lineToRelative(0.185f, 0.281f)
                lineToRelative(0.07f, 0.097f)
                quadToRelative(0.12f, 0.164f, 0.258f, 0.329f)
                lineToRelative(0.197f, 0.224f)
                horizontalLineToRelative(0.649f)
                curveToRelative(1.037f, -2.271f, 2.777f, -3.946f, 5.343f, -5.086f)
                arcToRelative(1f, 1f, 0f, false, false, -0.812f, -1.828f)
            }
        }.build()
        return _Leaf!!
    }

@Suppress("ObjectPropertyName")
private var _Leaf: ImageVector? = null
