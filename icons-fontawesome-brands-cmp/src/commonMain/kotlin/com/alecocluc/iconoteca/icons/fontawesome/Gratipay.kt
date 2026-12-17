package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Gratipay: ImageVector
    get() {
        if (_Gratipay != null) {
            return _Gratipay!!
        }
        _Gratipay = ImageVector.Builder(
            name = "Gratipay",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 0f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, 512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, -512f)
                close()
                moveTo(374.3f, 233.7f)
                lineTo(257.7f, 391.3f)
                lineTo(141.3f, 233.7f)
                curveToRelative(-9f, -12.3f, -19.7f, -52f, 14f, -74.3f)
                curveToRelative(29f, -18.7f, 56.4f, -4.3f, 70.7f, 12.3f)
                curveToRelative(16.4f, 18.5f, 48.1f, 17.4f, 63.7f, 0f)
                curveToRelative(14.3f, -16.6f, 41.7f, -31f, 70.3f, -12.3f)
                curveToRelative(34f, 22.3f, 23.3f, 61.9f, 14.2f, 74.3f)
                close()
            }
        }.build()
        return _Gratipay!!
    }

@Suppress("ObjectPropertyName")
private var _Gratipay: ImageVector? = null
