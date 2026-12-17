package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Circles: ImageVector
    get() {
        if (_Circles != null) {
            return _Circles!!
        }
        _Circles = ImageVector.Builder(
            name = "Circles",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(685f, 41f)
                quadTo(782f, 41f, 850.5f, 109.5f)
                quadTo(919f, 178f, 919f, 275f)
                quadTo(919f, 373f, 850.5f, 441.5f)
                quadTo(782f, 510f, 685f, 510f)
                quadTo(587f, 510f, 518.5f, 441.5f)
                quadTo(450f, 373f, 450f, 275f)
                quadTo(450f, 178f, 518.5f, 109.5f)
                quadTo(587f, 41f, 685f, 41f)
                close()
                moveTo(107f, 659f)
                quadTo(80f, 594f, 80f, 522f)
                quadTo(80f, 404f, 149f, 309f)
                quadTo(218f, 214f, 331f, 178f)
                quadTo(358f, 170f, 378.5f, 183.5f)
                quadTo(399f, 197f, 394f, 218f)
                quadTo(380f, 291f, 402.5f, 361.5f)
                quadTo(425f, 432f, 478f, 484f)
                quadTo(530f, 535f, 599f, 555f)
                quadTo(668f, 575f, 740f, 564f)
                quadTo(762f, 560f, 775.5f, 578f)
                quadTo(789f, 596f, 784f, 619f)
                quadTo(749f, 735f, 654f, 807.5f)
                quadTo(559f, 880f, 438f, 880f)
                quadTo(366f, 880f, 301f, 853f)
                quadTo(236f, 826f, 185f, 775f)
                quadTo(134f, 724f, 107f, 659f)
                close()
            }
        }.build()
        return _Circles!!
    }

@Suppress("ObjectPropertyName")
private var _Circles: ImageVector? = null
