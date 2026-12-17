package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.OfflinePin: ImageVector
    get() {
        if (_OfflinePin != null) {
            return _OfflinePin!!
        }
        _OfflinePin = ImageVector.Builder(
            name = "OfflinePin",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(350f, 680f)
                lineTo(610f, 680f)
                quadTo(623f, 680f, 631.5f, 671.5f)
                quadTo(640f, 663f, 640f, 650f)
                quadTo(640f, 637f, 631.5f, 628.5f)
                quadTo(623f, 620f, 610f, 620f)
                lineTo(350f, 620f)
                quadTo(337f, 620f, 328.5f, 628.5f)
                quadTo(320f, 637f, 320f, 650f)
                quadTo(320f, 663f, 328.5f, 671.5f)
                quadTo(337f, 680f, 350f, 680f)
                close()
                moveTo(437f, 464f)
                lineTo(365f, 392f)
                quadTo(356f, 383f, 342.5f, 383.5f)
                quadTo(329f, 384f, 320f, 393f)
                quadTo(311f, 402f, 311f, 415.5f)
                quadTo(311f, 429f, 320f, 438f)
                lineTo(416f, 533f)
                quadTo(425f, 542f, 437f, 542f)
                quadTo(449f, 542f, 458f, 533f)
                lineTo(639f, 352f)
                quadTo(648f, 343f, 648f, 329.5f)
                quadTo(648f, 316f, 639f, 307f)
                quadTo(630f, 298f, 616.5f, 298f)
                quadTo(603f, 298f, 594f, 307f)
                lineTo(437f, 464f)
                close()
                moveTo(480f, 880f)
                quadTo(398f, 880f, 325f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635f)
                quadTo(80f, 562f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 325f, 111.5f)
                quadTo(398f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 562f, 848.5f, 635f)
                quadTo(817f, 708f, 763f, 762.5f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
                moveTo(480f, 820f)
                quadTo(622f, 820f, 721f, 720.5f)
                quadTo(820f, 621f, 820f, 480f)
                quadTo(820f, 338f, 721f, 239f)
                quadTo(622f, 140f, 480f, 140f)
                quadTo(339f, 140f, 239.5f, 239f)
                quadTo(140f, 338f, 140f, 480f)
                quadTo(140f, 621f, 239.5f, 720.5f)
                quadTo(339f, 820f, 480f, 820f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _OfflinePin!!
    }

@Suppress("ObjectPropertyName")
private var _OfflinePin: ImageVector? = null
