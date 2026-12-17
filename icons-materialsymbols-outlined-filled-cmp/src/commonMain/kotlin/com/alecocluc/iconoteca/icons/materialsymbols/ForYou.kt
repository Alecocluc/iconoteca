package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ForYou: ImageVector
    get() {
        if (_ForYou != null) {
            return _ForYou!!
        }
        _ForYou = ImageVector.Builder(
            name = "ForYou",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(648.5f, 468f)
                quadTo(734f, 455f, 800f, 427f)
                lineTo(800f, 815f)
                quadTo(738f, 844f, 650.5f, 862f)
                quadTo(563f, 880f, 480f, 880f)
                quadTo(397f, 880f, 309.5f, 862f)
                quadTo(222f, 844f, 160f, 815f)
                lineTo(160f, 427f)
                quadTo(226f, 455f, 311.5f, 468f)
                quadTo(397f, 481f, 480f, 481f)
                quadTo(563f, 481f, 648.5f, 468f)
                close()
                moveTo(589.5f, 124.5f)
                quadTo(634f, 169f, 634f, 234f)
                quadTo(634f, 299f, 589.5f, 343.5f)
                quadTo(545f, 388f, 480f, 388f)
                quadTo(415f, 388f, 370.5f, 343.5f)
                quadTo(326f, 299f, 326f, 234f)
                quadTo(326f, 169f, 370.5f, 124.5f)
                quadTo(415f, 80f, 480f, 80f)
                quadTo(545f, 80f, 589.5f, 124.5f)
                close()
            }
        }.build()
        return _ForYou!!
    }

@Suppress("ObjectPropertyName")
private var _ForYou: ImageVector? = null
