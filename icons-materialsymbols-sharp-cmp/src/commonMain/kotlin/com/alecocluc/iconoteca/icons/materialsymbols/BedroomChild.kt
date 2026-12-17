package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.BedroomChild: ImageVector
    get() {
        if (_BedroomChild != null) {
            return _BedroomChild!!
        }
        _BedroomChild = ImageVector.Builder(
            name = "BedroomChild",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(238f, 678f)
                lineTo(288f, 678f)
                lineTo(288f, 615f)
                lineTo(672f, 615f)
                lineTo(672f, 678f)
                lineTo(722f, 678f)
                lineTo(722f, 436f)
                lineTo(658f, 436f)
                lineTo(658f, 295f)
                lineTo(302f, 295f)
                lineTo(302f, 436f)
                lineTo(238f, 436f)
                lineTo(238f, 678f)
                close()
                moveTo(352f, 433f)
                lineTo(352f, 345f)
                lineTo(608f, 345f)
                lineTo(608f, 433f)
                lineTo(352f, 433f)
                close()
                moveTo(288f, 565f)
                lineTo(288f, 482f)
                lineTo(672f, 482f)
                lineTo(672f, 565f)
                lineTo(288f, 565f)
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
        return _BedroomChild!!
    }

@Suppress("ObjectPropertyName")
private var _BedroomChild: ImageVector? = null
