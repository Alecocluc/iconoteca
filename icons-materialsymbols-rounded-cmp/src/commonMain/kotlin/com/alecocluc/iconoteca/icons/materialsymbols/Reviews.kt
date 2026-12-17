package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Reviews: ImageVector
    get() {
        if (_Reviews != null) {
            return _Reviews!!
        }
        _Reviews = ImageVector.Builder(
            name = "Reviews",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 499f)
                lineTo(567f, 552f)
                quadTo(575f, 557f, 583f, 551f)
                quadTo(591f, 545f, 589f, 535f)
                lineTo(566f, 437f)
                lineTo(643f, 370f)
                quadTo(651f, 363f, 647.5f, 354f)
                quadTo(644f, 345f, 634f, 344f)
                lineTo(533f, 336f)
                lineTo(494f, 243f)
                quadTo(490.13f, 234f, 480.06f, 234f)
                quadTo(470f, 234f, 466f, 243f)
                lineTo(427f, 336f)
                lineTo(326f, 344f)
                quadTo(316f, 345f, 312.5f, 354f)
                quadTo(309f, 363f, 317f, 370f)
                lineTo(394f, 437f)
                lineTo(371f, 535f)
                quadTo(369f, 545f, 377f, 551f)
                quadTo(385f, 557f, 393f, 552f)
                lineTo(480f, 499f)
                close()
                moveTo(240f, 720f)
                lineTo(131f, 829f)
                quadTo(117f, 843f, 98.5f, 835.34f)
                quadTo(80f, 827.69f, 80f, 808f)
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
                moveTo(214f, 660f)
                lineTo(820f, 660f)
                lineTo(820f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 740f)
                lineTo(214f, 660f)
                close()
                moveTo(140f, 660f)
                lineTo(140f, 140f)
                lineTo(140f, 660f)
                close()
            }
        }.build()
        return _Reviews!!
    }

@Suppress("ObjectPropertyName")
private var _Reviews: ImageVector? = null
