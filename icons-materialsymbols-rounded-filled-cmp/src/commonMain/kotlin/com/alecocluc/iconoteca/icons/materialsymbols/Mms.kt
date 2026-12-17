package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Mms: ImageVector
    get() {
        if (_Mms != null) {
            return _Mms!!
        }
        _Mms = ImageVector.Builder(
            name = "Mms",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(283f, 560f)
                lineTo(683f, 560f)
                quadTo(692f, 560f, 696.5f, 552f)
                quadTo(701f, 544f, 695f, 536f)
                lineTo(583f, 389f)
                quadTo(578f, 383f, 571f, 383f)
                quadTo(564f, 383f, 559f, 389f)
                lineTo(445f, 540f)
                lineTo(365f, 442f)
                quadTo(360f, 436f, 353f, 436f)
                quadTo(346f, 436f, 341f, 442f)
                lineTo(271f, 536f)
                quadTo(266f, 544f, 270f, 552f)
                quadTo(274f, 560f, 283f, 560f)
                close()
                moveTo(240f, 720f)
                lineTo(131f, 829f)
                quadTo(117f, 843f, 98.5f, 835.5f)
                quadTo(80f, 828f, 80f, 808f)
                lineTo(80f, 140f)
                quadTo(80f, 116f, 98f, 98f)
                quadTo(116f, 80f, 140f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 660f)
                quadTo(880f, 684f, 862f, 702f)
                quadTo(844f, 720f, 820f, 720f)
                lineTo(240f, 720f)
                close()
            }
        }.build()
        return _Mms!!
    }

@Suppress("ObjectPropertyName")
private var _Mms: ImageVector? = null
