package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PinterestLogo: ImageVector
    get() {
        if (_PinterestLogo != null) {
            return _PinterestLogo!!
        }
        _PinterestLogo = ImageVector.Builder(
            name = "PinterestLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212f, 112f)
                curveToRelative(0f, 21.53f, -7.5f, 41.18f, -21.12f, 55.34f)
                curveTo(178.26f, 180.47f, 161.17f, 188f, 144f, 188f)
                curveToRelative(-21.35f, 0f, -33.52f, -8.76f, -39.76f, -15.57f)
                lineTo(91.89f, 224.92f)
                arcTo(4f, 4f, 0f, false, true, 88f, 228f)
                arcToRelative(4.2f, 4.2f, 0f, false, true, -0.92f, -0.11f)
                arcToRelative(4f, 4f, 0f, false, true, -3f, -4.81f)
                lineToRelative(32f, -136f)
                arcToRelative(4f, 4f, 0f, false, true, 7.78f, 1.84f)
                lineToRelative(-17.28f, 73.45f)
                curveTo(109f, 166.42f, 119f, 180f, 144f, 180f)
                curveToRelative(29.49f, 0f, 60f, -25.44f, 60f, -68f)
                arcTo(76f, 76f, 0f, true, false, 62.17f, 150f)
                arcToRelative(4f, 4f, 0f, false, true, -6.93f, 4f)
                arcTo(84f, 84f, 0f, true, true, 212f, 112f)
                close()
            }
        }.build()
        return _PinterestLogo!!
    }

@Suppress("ObjectPropertyName")
private var _PinterestLogo: ImageVector? = null
