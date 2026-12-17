package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.AnimatedImages: ImageVector
    get() {
        if (_AnimatedImages != null) {
            return _AnimatedImages!!
        }
        _AnimatedImages = ImageVector.Builder(
            name = "AnimatedImages",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(490f, 521f)
                lineTo(702f, 380f)
                lineTo(490f, 239f)
                lineTo(490f, 521f)
                close()
                moveTo(684f, 762f)
                lineTo(806f, 762f)
                lineTo(815f, 807f)
                lineTo(154f, 886f)
                lineTo(74f, 269f)
                lineTo(199f, 255f)
                lineTo(199f, 316f)
                lineTo(141f, 322f)
                lineTo(206f, 820f)
                lineTo(684f, 762f)
                close()
                moveTo(258f, 702f)
                lineTo(258f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 702f)
                lineTo(258f, 702f)
                close()
                moveTo(318f, 642f)
                lineTo(820f, 642f)
                lineTo(820f, 140f)
                lineTo(318f, 140f)
                lineTo(318f, 642f)
                close()
                moveTo(206f, 820f)
                close()
                moveTo(569f, 391f)
                close()
            }
        }.build()
        return _AnimatedImages!!
    }

@Suppress("ObjectPropertyName")
private var _AnimatedImages: ImageVector? = null
