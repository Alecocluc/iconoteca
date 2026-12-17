package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Atr: ImageVector
    get() {
        if (_Atr != null) {
            return _Atr!!
        }
        _Atr = ImageVector.Builder(
            name = "Atr",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230f, 800f)
                quadTo(185f, 800f, 152.5f, 767.5f)
                quadTo(120f, 735f, 120f, 690f)
                quadTo(120f, 645f, 152.5f, 612.5f)
                quadTo(185f, 580f, 230f, 580f)
                quadTo(275f, 580f, 307.5f, 612.5f)
                quadTo(340f, 645f, 340f, 690f)
                quadTo(340f, 735f, 307.5f, 767.5f)
                quadTo(275f, 800f, 230f, 800f)
                close()
                moveTo(730f, 800f)
                quadTo(685f, 800f, 652.5f, 767.5f)
                quadTo(620f, 735f, 620f, 690f)
                quadTo(620f, 645f, 652.5f, 612.5f)
                quadTo(685f, 580f, 730f, 580f)
                quadTo(776f, 580f, 808f, 612.5f)
                quadTo(840f, 645f, 840f, 690f)
                quadTo(840f, 735f, 808f, 767.5f)
                quadTo(776f, 800f, 730f, 800f)
                close()
                moveTo(402.5f, 347.5f)
                quadTo(370f, 315f, 370f, 270f)
                quadTo(370f, 225f, 402.5f, 192.5f)
                quadTo(435f, 160f, 480f, 160f)
                quadTo(525f, 160f, 557.5f, 192.5f)
                quadTo(590f, 225f, 590f, 270f)
                quadTo(590f, 315f, 557.5f, 347.5f)
                quadTo(525f, 380f, 480f, 380f)
                quadTo(435f, 380f, 402.5f, 347.5f)
                close()
            }
        }.build()
        return _Atr!!
    }

@Suppress("ObjectPropertyName")
private var _Atr: ImageVector? = null
