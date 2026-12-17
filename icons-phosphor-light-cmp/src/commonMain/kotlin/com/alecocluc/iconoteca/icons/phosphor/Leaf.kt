package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Leaf: ImageVector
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
                moveTo(221.45f, 40.19f)
                arcToRelative(6f, 6f, 0f, false, false, -5.64f, -5.64f)
                curveTo(140.43f, 30.11f, 80.14f, 52.71f, 54.53f, 95f)
                curveToRelative(-17.44f, 28.79f, -16.76f, 62.8f, 1.79f, 96.2f)
                lineTo(35.76f, 211.76f)
                arcToRelative(6f, 6f, 0f, true, false, 8.48f, 8.48f)
                lineTo(64.8f, 199.68f)
                curveToRelative(17.27f, 9.59f, 34.7f, 14.41f, 51.49f, 14.41f)
                arcTo(85.38f, 85.38f, 0f, false, false, 161f, 201.47f)
                curveTo(203.29f, 175.86f, 225.88f, 115.57f, 221.45f, 40.19f)
                close()
                moveToRelative(-66.66f, 151f)
                curveToRelative(-24.08f, 14.58f, -52.64f, 14.37f, -81.13f, -0.39f)
                lineToRelative(90.59f, -90.59f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, -8.48f)
                lineTo(65.18f, 182.34f)
                curveToRelative(-14.76f, -28.49f, -15f, -57f, -0.39f, -81.13f)
                curveToRelative(22.68f, -37.43f, 76.63f, -57.8f, 145f, -54.95f)
                curveTo(212.59f, 114.58f, 192.22f, 168.54f, 154.79f, 191.21f)
                close()
            }
        }.build()
        return _Leaf!!
    }

@Suppress("ObjectPropertyName")
private var _Leaf: ImageVector? = null
