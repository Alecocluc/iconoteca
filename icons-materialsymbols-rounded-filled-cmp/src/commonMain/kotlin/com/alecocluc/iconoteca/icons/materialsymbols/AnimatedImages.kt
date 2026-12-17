package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AnimatedImages: ImageVector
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
                moveTo(537f, 490f)
                lineTo(664f, 405f)
                quadTo(678f, 396f, 678f, 380f)
                quadTo(678f, 364f, 664f, 355f)
                lineTo(537f, 270f)
                quadTo(522f, 260f, 506f, 268.5f)
                quadTo(490f, 277f, 490f, 295f)
                lineTo(490f, 465f)
                quadTo(490f, 483f, 506f, 491.5f)
                quadTo(522f, 500f, 537f, 490f)
                close()
                moveTo(213f, 879f)
                quadTo(188f, 882f, 168.5f, 867.5f)
                quadTo(149f, 853f, 146f, 828f)
                lineTo(82f, 330f)
                quadTo(79f, 305f, 94f, 285f)
                quadTo(109f, 265f, 134f, 262f)
                lineTo(198f, 255f)
                lineTo(198f, 642f)
                quadTo(198f, 692f, 232.5f, 727f)
                quadTo(267f, 762f, 317f, 762f)
                lineTo(806f, 762f)
                quadTo(806f, 782f, 794f, 796.5f)
                quadTo(782f, 811f, 762f, 813f)
                lineTo(213f, 879f)
                close()
                moveTo(318f, 702f)
                quadTo(294f, 702f, 276f, 684f)
                quadTo(258f, 666f, 258f, 642f)
                lineTo(258f, 140f)
                quadTo(258f, 116f, 276f, 98f)
                quadTo(294f, 80f, 318f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 642f)
                quadTo(880f, 666f, 862f, 684f)
                quadTo(844f, 702f, 820f, 702f)
                lineTo(318f, 702f)
                close()
            }
        }.build()
        return _AnimatedImages!!
    }

@Suppress("ObjectPropertyName")
private var _AnimatedImages: ImageVector? = null
