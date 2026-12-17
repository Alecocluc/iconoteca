package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.BedroomParent: ImageVector
    get() {
        if (_BedroomParent != null) {
            return _BedroomParent!!
        }
        _BedroomParent = ImageVector.Builder(
            name = "BedroomParent",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 678f)
                lineTo(244f, 678f)
                lineTo(244f, 615f)
                lineTo(716f, 615f)
                lineTo(716f, 678f)
                lineTo(780f, 678f)
                lineTo(780f, 432f)
                lineTo(732f, 432f)
                lineTo(732f, 295f)
                lineTo(228f, 295f)
                lineTo(228f, 432f)
                lineTo(180f, 432f)
                lineTo(180f, 678f)
                close()
                moveTo(505f, 432f)
                lineTo(505f, 345f)
                lineTo(682f, 345f)
                lineTo(682f, 432f)
                lineTo(505f, 432f)
                close()
                moveTo(278f, 432f)
                lineTo(278f, 345f)
                lineTo(455f, 345f)
                lineTo(455f, 432f)
                lineTo(278f, 432f)
                close()
                moveTo(244f, 565f)
                lineTo(244f, 483f)
                lineTo(716f, 483f)
                lineTo(716f, 565f)
                lineTo(244f, 565f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(140f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 820f)
                close()
                moveTo(140f, 820f)
                lineTo(140f, 140f)
                lineTo(140f, 820f)
                close()
            }
        }.build()
        return _BedroomParent!!
    }

@Suppress("ObjectPropertyName")
private var _BedroomParent: ImageVector? = null
