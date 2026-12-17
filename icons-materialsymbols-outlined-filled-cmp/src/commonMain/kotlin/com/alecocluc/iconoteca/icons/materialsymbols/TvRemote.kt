package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TvRemote: ImageVector
    get() {
        if (_TvRemote != null) {
            return _TvRemote!!
        }
        _TvRemote = ImageVector.Builder(
            name = "TvRemote",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(579f, 579f)
                quadTo(620f, 538f, 620f, 480f)
                quadTo(620f, 422f, 579f, 381f)
                quadTo(538f, 340f, 480f, 340f)
                quadTo(422f, 340f, 381f, 381f)
                quadTo(340f, 422f, 340f, 480f)
                quadTo(340f, 538f, 381f, 579f)
                quadTo(422f, 620f, 480f, 620f)
                quadTo(538f, 620f, 579f, 579f)
                close()
                moveTo(340f, 920f)
                quadTo(316f, 920f, 298f, 902f)
                quadTo(280f, 884f, 280f, 860f)
                lineTo(280f, 100f)
                quadTo(280f, 76f, 298f, 58f)
                quadTo(316f, 40f, 340f, 40f)
                lineTo(620f, 40f)
                quadTo(644f, 40f, 662f, 58f)
                quadTo(680f, 76f, 680f, 100f)
                lineTo(680f, 860f)
                quadTo(680f, 884f, 662f, 902f)
                quadTo(644f, 920f, 620f, 920f)
                lineTo(340f, 920f)
                close()
                moveTo(441f, 519f)
                quadTo(425f, 503f, 425f, 480f)
                quadTo(425f, 457f, 441f, 441f)
                quadTo(457f, 425f, 480f, 425f)
                quadTo(503f, 425f, 519f, 441f)
                quadTo(535f, 457f, 535f, 480f)
                quadTo(535f, 503f, 519f, 519f)
                quadTo(503f, 535f, 480f, 535f)
                quadTo(457f, 535f, 441f, 519f)
                close()
                moveTo(501.5f, 221.5f)
                quadTo(510f, 213f, 510f, 200f)
                quadTo(510f, 187f, 501.5f, 178.5f)
                quadTo(493f, 170f, 480f, 170f)
                quadTo(467f, 170f, 458.5f, 178.5f)
                quadTo(450f, 187f, 450f, 200f)
                quadTo(450f, 213f, 458.5f, 221.5f)
                quadTo(467f, 230f, 480f, 230f)
                quadTo(493f, 230f, 501.5f, 221.5f)
                close()
            }
        }.build()
        return _TvRemote!!
    }

@Suppress("ObjectPropertyName")
private var _TvRemote: ImageVector? = null
