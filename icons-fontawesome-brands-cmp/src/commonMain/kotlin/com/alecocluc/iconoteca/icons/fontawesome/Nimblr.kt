package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Nimblr: ImageVector
    get() {
        if (_Nimblr != null) {
            return _Nimblr!!
        }
        _Nimblr = ImageVector.Builder(
            name = "Nimblr",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(246.6f, 353.3f)
                arcToRelative(27f, 27f, 0f, true, true, 0f, -54f)
                arcToRelative(27f, 27f, 0f, true, true, 0f, 54f)
                close()
                moveToRelative(-79.4f, -27f)
                arcToRelative(27.1f, 27.1f, 0f, true, true, -54.3f, 0f)
                arcToRelative(27.1f, 27.1f, 0f, true, true, 54.3f, 0f)
                close()
                moveTo(191.8f, 159f)
                curveTo(157f, 159f, 89.4f, 178.8f, 59.2f, 227f)
                lineTo(14f, 0f)
                lineTo(14f, 335.5f)
                curveTo(14f, 433.1f, 93.6f, 512f, 191.8f, 512f)
                reflectiveCurveTo(369.5f, 433f, 369.5f, 335.5f)
                reflectiveCurveTo(290.1f, 159f, 191.8f, 159f)
                close()
                moveToRelative(0f, 308.1f)
                curveToRelative(-73.3f, 0f, -132.5f, -58.9f, -132.5f, -131.6f)
                reflectiveCurveToRelative(59.2f, -131.6f, 132.5f, -131.6f)
                reflectiveCurveToRelative(132.5f, 58.9f, 132.5f, 131.5f)
                reflectiveCurveToRelative(-59.3f, 131.6f, -132.5f, 131.6f)
                lineToRelative(0f, 0.1f)
                close()
            }
        }.build()
        return _Nimblr!!
    }

@Suppress("ObjectPropertyName")
private var _Nimblr: ImageVector? = null
