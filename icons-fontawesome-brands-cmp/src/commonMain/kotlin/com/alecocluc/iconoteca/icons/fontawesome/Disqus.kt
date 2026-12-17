package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Disqus: ImageVector
    get() {
        if (_Disqus != null) {
            return _Disqus!!
        }
        _Disqus = ImageVector.Builder(
            name = "Disqus",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(290.2f, 512f)
                curveToRelative(-62.6f, 0f, -119.9f, -22.9f, -164.2f, -60.8f)
                lineTo(17f, 466.1f)
                lineTo(59.1f, 362.2f)
                curveToRelative(-14.7f, -32.4f, -22.9f, -68.3f, -22.9f, -106.2f)
                curveToRelative(0f, -141.4f, 113.7f, -256f, 254f, -256f)
                curveToRelative(140.3f, 0f, 254f, 114.6f, 254f, 256f)
                curveToRelative(0f, 141.4f, -113.7f, 256f, -254f, 256f)
                close()
                moveTo(428.9f, 255.3f)
                lineToRelative(0f, -0.7f)
                curveTo(428.9f, 180.7f, 376.8f, 128f, 287f, 128f)
                lineToRelative(-97f, 0f)
                lineToRelative(0f, 256f)
                lineToRelative(95.6f, 0f)
                curveToRelative(90.5f, 0f, 143.4f, -54.9f, 143.4f, -128.7f)
                close()
                moveTo(288f, 321.1f)
                lineToRelative(-28.4f, 0f)
                lineToRelative(0f, -130.2f)
                lineToRelative(28.4f, 0f)
                curveToRelative(41.7f, 0f, 69.3f, 23.8f, 69.3f, 64.7f)
                lineToRelative(0f, 0.7f)
                curveToRelative(0f, 41.3f, -27.7f, 64.7f, -69.3f, 64.7f)
                close()
            }
        }.build()
        return _Disqus!!
    }

@Suppress("ObjectPropertyName")
private var _Disqus: ImageVector? = null
