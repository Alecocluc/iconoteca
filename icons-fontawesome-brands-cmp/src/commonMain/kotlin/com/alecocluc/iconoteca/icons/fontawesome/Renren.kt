package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Renren: ImageVector
    get() {
        if (_Renren != null) {
            return _Renren!!
        }
        _Renren = ImageVector.Builder(
            name = "Renren",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(214f, 169.1f)
                curveTo(214f, 279.5f, 153f, 374.5f, 66.4f, 416.5f)
                curveTo(30f, 373.2f, 8f, 317.7f, 8f, 256.6f)
                curveTo(8f, 133.9f, 97.1f, 32.2f, 214f, 12.5f)
                lineToRelative(0f, 156.6f)
                close()
                moveTo(255f, 504f)
                curveToRelative(-42.9f, 0f, -83.3f, -11f, -118.5f, -30.4f)
                curveToRelative(57.2f, -36.1f, 103.4f, -90.7f, 118.5f, -154.6f)
                curveToRelative(15.5f, 63.9f, 61.7f, 118.5f, 118.8f, 154.7f)
                curveToRelative(-35.1f, 19.3f, -75.5f, 30.3f, -118.8f, 30.3f)
                close()
                moveToRelative(190.6f, -87.5f)
                curveTo(359f, 374.5f, 298f, 279.6f, 298f, 169.1f)
                lineToRelative(0f, -156.6f)
                curveToRelative(116.9f, 19.7f, 206f, 121.4f, 206f, 244.1f)
                curveToRelative(0f, 61.1f, -22f, 116.6f, -58.4f, 159.9f)
                close()
            }
        }.build()
        return _Renren!!
    }

@Suppress("ObjectPropertyName")
private var _Renren: ImageVector? = null
