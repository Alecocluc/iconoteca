package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HowToReg: ImageVector
    get() {
        if (_HowToReg != null) {
            return _HowToReg!!
        }
        _HowToReg = ImageVector.Builder(
            name = "HowToReg",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(625f, 816f)
                lineTo(484f, 675f)
                lineTo(526f, 633f)
                lineTo(625f, 732f)
                lineTo(838f, 519f)
                lineTo(880f, 561f)
                lineTo(625f, 816f)
                close()
                moveTo(292f, 436f)
                quadTo(250f, 394f, 250f, 328f)
                quadTo(250f, 262f, 292f, 220f)
                quadTo(334f, 178f, 400f, 178f)
                quadTo(466f, 178f, 508f, 220f)
                quadTo(550f, 262f, 550f, 328f)
                quadTo(550f, 394f, 508f, 436f)
                quadTo(466f, 478f, 400f, 478f)
                quadTo(334f, 478f, 292f, 436f)
                close()
                moveTo(528f, 556f)
                lineTo(404f, 685f)
                lineTo(519f, 800f)
                lineTo(80f, 800f)
                lineTo(80f, 706f)
                quadTo(80f, 672f, 97f, 643.5f)
                quadTo(114f, 615f, 148f, 600f)
                quadTo(220f, 568f, 280f, 554f)
                quadTo(340f, 540f, 400f, 540f)
                quadTo(429f, 540f, 461.5f, 543.5f)
                quadTo(494f, 547f, 528f, 556f)
                close()
            }
        }.build()
        return _HowToReg!!
    }

@Suppress("ObjectPropertyName")
private var _HowToReg: ImageVector? = null
