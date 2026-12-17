package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Circles: ImageVector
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
                moveTo(688f, 570f)
                quadTo(716f, 570f, 743.5f, 564.5f)
                quadTo(771f, 559f, 798f, 551f)
                quadTo(783f, 691f, 680.5f, 785.5f)
                quadTo(578f, 880f, 438f, 880f)
                quadTo(364f, 880f, 298.5f, 852f)
                quadTo(233f, 824f, 184.5f, 775.5f)
                quadTo(136f, 727f, 108f, 661.5f)
                quadTo(80f, 596f, 80f, 522f)
                quadTo(80f, 380f, 175f, 276.5f)
                quadTo(270f, 173f, 412f, 162f)
                quadTo(400f, 188f, 395f, 217f)
                quadTo(390f, 246f, 390f, 275f)
                quadTo(390f, 398f, 477f, 484f)
                quadTo(564f, 570f, 688f, 570f)
                close()
            }
        }.build()
        return _Circles!!
    }

@Suppress("ObjectPropertyName")
private var _Circles: ImageVector? = null
