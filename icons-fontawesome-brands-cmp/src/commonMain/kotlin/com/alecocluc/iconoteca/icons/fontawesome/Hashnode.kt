package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Hashnode: ImageVector
    get() {
        if (_Hashnode != null) {
            return _Hashnode!!
        }
        _Hashnode = ImageVector.Builder(
            name = "Hashnode",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(35.7f, 171.1f)
                curveToRelative(-46.9f, 46f, -46.9f, 122.9f, 0f, 169.8f)
                lineTo(171.6f, 476.8f)
                curveToRelative(46f, 46.9f, 122.9f, 46.9f, 169.8f, 0f)
                lineTo(477.3f, 340.9f)
                curveToRelative(46.9f, -46.9f, 46.9f, -123.8f, 0f, -169.8f)
                lineTo(341.4f, 35.2f)
                curveToRelative(-46.9f, -46.9f, -123.8f, -46.9f, -169.8f, 0f)
                lineTo(35.7f, 171.1f)
                close()
                moveTo(196f, 196.5f)
                arcToRelative(84.5f, 84.5f, 0f, true, true, 120f, 119f)
                arcToRelative(84.5f, 84.5f, 0f, true, true, -120f, -119f)
                close()
            }
        }.build()
        return _Hashnode!!
    }

@Suppress("ObjectPropertyName")
private var _Hashnode: ImageVector? = null
