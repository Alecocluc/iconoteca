package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Resolving: ImageVector
    get() {
        if (_Resolving != null) {
            return _Resolving!!
        }
        _Resolving = ImageVector.Builder(
            name = "Resolving",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(289.2f, 278.2f)
                curveToRelative(46f, -13.3f, 49.6f, -23.5f, 44f, -43.4f)
                lineTo(322f, 195.5f)
                curveToRelative(-6.1f, -20.9f, -18.4f, -28.1f, -71.1f, -12.8f)
                lineToRelative(-188.2f, 54.1f)
                lineToRelative(28.6f, 98.6f)
                lineToRelative(197.9f, -57.2f)
                close()
                moveTo(256.5f, 8f)
                curveTo(139.4f, 8f, 41.2f, 88.7f, 15.2f, 197.5f)
                lineToRelative(221.9f, -63.9f)
                curveToRelative(34.8f, -10.2f, 54.2f, -11.7f, 79.3f, -8.2f)
                curveToRelative(36.3f, 6.1f, 52.7f, 25f, 61.4f, 55.2f)
                lineToRelative(10.7f, 37.8f)
                curveToRelative(8.2f, 28.1f, 1f, 50.6f, -23.5f, 73.6f)
                curveToRelative(-19.4f, 17.4f, -31.2f, 24.5f, -61.4f, 33.2f)
                lineToRelative(-92.6f, 26.6f)
                lineToRelative(220.4f, 27.1f)
                lineToRelative(9.7f, 34.2f)
                lineToRelative(-48.1f, 13.3f)
                lineToRelative(-286.8f, -37.3f)
                lineToRelative(23f, 80.2f)
                curveTo(166f, 491.3f, 209.5f, 504f, 255.5f, 504f)
                curveTo(392.5f, 504f, 504f, 392.6f, 504f, 255.7f)
                curveTo(505f, 119.4f, 393.5f, 8f, 256.5f, 8f)
                close()
                moveTo(46.3f, 388.6f)
                lineTo(8f, 256.8f)
                curveToRelative(0f, 48.5f, 14.3f, 93.4f, 38.3f, 131.8f)
                close()
            }
        }.build()
        return _Resolving!!
    }

@Suppress("ObjectPropertyName")
private var _Resolving: ImageVector? = null
