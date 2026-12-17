package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HdrWeak: ImageVector
    get() {
        if (_HdrWeak != null) {
            return _HdrWeak!!
        }
        _HdrWeak = ImageVector.Builder(
            name = "HdrWeak",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(82.5f, 585.5f)
                quadTo(39f, 542f, 39f, 479f)
                quadTo(39f, 416f, 82.5f, 372.5f)
                quadTo(126f, 329f, 189f, 329f)
                quadTo(252f, 329f, 295.5f, 372.5f)
                quadTo(339f, 416f, 339f, 479f)
                quadTo(339f, 542f, 295.5f, 585.5f)
                quadTo(252f, 629f, 189f, 629f)
                quadTo(126f, 629f, 82.5f, 585.5f)
                close()
                moveTo(511.5f, 648.5f)
                quadTo(442f, 579f, 442f, 479f)
                quadTo(442f, 379f, 511.5f, 309.5f)
                quadTo(581f, 240f, 681f, 240f)
                quadTo(781f, 240f, 850.5f, 309.5f)
                quadTo(920f, 379f, 920f, 479f)
                quadTo(920f, 579f, 850.5f, 648.5f)
                quadTo(781f, 718f, 681f, 718f)
                quadTo(581f, 718f, 511.5f, 648.5f)
                close()
                moveTo(808f, 606f)
                quadTo(860f, 554f, 860f, 479f)
                quadTo(860f, 404f, 808f, 352f)
                quadTo(756f, 300f, 681f, 300f)
                quadTo(606f, 300f, 554f, 352f)
                quadTo(502f, 404f, 502f, 479f)
                quadTo(502f, 554f, 554f, 606f)
                quadTo(606f, 658f, 681f, 658f)
                quadTo(756f, 658f, 808f, 606f)
                close()
            }
        }.build()
        return _HdrWeak!!
    }

@Suppress("ObjectPropertyName")
private var _HdrWeak: ImageVector? = null
