package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.CreativeCommonsSa: ImageVector
    get() {
        if (_CreativeCommonsSa != null) {
            return _CreativeCommonsSa!!
        }
        _CreativeCommonsSa = ImageVector.Builder(
            name = "CreativeCommonsSa",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(255.6f, 8f)
                curveTo(397.4f, 8f, 504f, 118.1f, 504f, 256f)
                curveTo(504f, 403.1f, 385.5f, 504f, 255.6f, 504f)
                curveTo(121.6f, 504f, 8f, 394.5f, 8f, 256f)
                curveTo(8f, 123.1f, 112.7f, 8f, 255.6f, 8f)
                close()
                moveToRelative(0.8f, 44.7f)
                curveToRelative(-118.2f, 0f, -203.7f, 97.9f, -203.7f, 203.3f)
                curveToRelative(0f, 109.8f, 91.2f, 202.8f, 203.7f, 202.8f)
                curveToRelative(103.2f, 0f, 202.8f, -81.1f, 202.8f, -202.8f)
                curveToRelative(0.1f, -113.8f, -90.2f, -203.3f, -202.8f, -203.3f)
                close()
                moveTo(145.7f, 221f)
                curveToRelative(13f, -83.9f, 80.5f, -95.7f, 108.9f, -95.7f)
                curveToRelative(99.8f, 0f, 127.5f, 82.5f, 127.5f, 134.2f)
                curveToRelative(0f, 63.6f, -41f, 132.9f, -128.9f, 132.9f)
                curveToRelative(-38.9f, 0f, -99.1f, -20f, -109.4f, -97f)
                lineToRelative(62.5f, 0f)
                curveToRelative(1.5f, 30.1f, 19.6f, 45.2f, 54.5f, 45.2f)
                curveToRelative(23.3f, 0f, 58f, -18.2f, 58f, -82.8f)
                curveToRelative(0f, -82.5f, -49.1f, -80.6f, -56.7f, -80.6f)
                curveToRelative(-33.1f, 0f, -51.7f, 14.6f, -55.8f, 43.8f)
                lineToRelative(18.2f, 0f)
                lineToRelative(-49.2f, 49.2f)
                lineToRelative(-49f, -49.2f)
                lineToRelative(19.4f, 0f)
                close()
            }
        }.build()
        return _CreativeCommonsSa!!
    }

@Suppress("ObjectPropertyName")
private var _CreativeCommonsSa: ImageVector? = null
