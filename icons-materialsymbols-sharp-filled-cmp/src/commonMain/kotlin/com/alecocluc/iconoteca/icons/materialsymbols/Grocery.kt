package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Grocery: ImageVector
    get() {
        if (_Grocery != null) {
            return _Grocery!!
        }
        _Grocery = ImageVector.Builder(
            name = "Grocery",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(646f, 880f)
                quadTo(546f, 880f, 479f, 813f)
                quadTo(412f, 746f, 412f, 646f)
                quadTo(412f, 546f, 479f, 479f)
                quadTo(546f, 412f, 646f, 412f)
                quadTo(746f, 412f, 813f, 479f)
                quadTo(880f, 546f, 880f, 646f)
                quadTo(880f, 746f, 813f, 813f)
                quadTo(746f, 880f, 646f, 880f)
                close()
                moveTo(646f, 820f)
                quadTo(718f, 820f, 769f, 769f)
                quadTo(820f, 718f, 820f, 646f)
                quadTo(820f, 574f, 769f, 523f)
                quadTo(718f, 472f, 646f, 472f)
                quadTo(574f, 472f, 523f, 523f)
                quadTo(472f, 574f, 472f, 646f)
                quadTo(472f, 718f, 523f, 769f)
                quadTo(574f, 820f, 646f, 820f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 387f)
                lineTo(180f, 170f)
                lineTo(124f, 170f)
                lineTo(124f, 80f)
                lineTo(453f, 80f)
                lineTo(453f, 170f)
                lineTo(397f, 170f)
                lineTo(493f, 392f)
                quadTo(481f, 398f, 468f, 407f)
                quadTo(455f, 416f, 444f, 425f)
                lineTo(329f, 170f)
                lineTo(247f, 170f)
                lineTo(140f, 401f)
                lineTo(140f, 740f)
                lineTo(364f, 740f)
                quadTo(367f, 755f, 374f, 771f)
                quadTo(381f, 787f, 389f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(646f, 362f)
                quadTo(610f, 362f, 586f, 338f)
                quadTo(562f, 314f, 562f, 278f)
                quadTo(562f, 242f, 586f, 218f)
                quadTo(610f, 194f, 646f, 194f)
                lineTo(646f, 362f)
                quadTo(646f, 326f, 670f, 302f)
                quadTo(694f, 278f, 730f, 278f)
                quadTo(766f, 278f, 790f, 302f)
                quadTo(814f, 326f, 814f, 362f)
                lineTo(646f, 362f)
                close()
            }
        }.build()
        return _Grocery!!
    }

@Suppress("ObjectPropertyName")
private var _Grocery: ImageVector? = null
