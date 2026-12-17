package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CellWifi: ImageVector
    get() {
        if (_CellWifi != null) {
            return _CellWifi!!
        }
        _CellWifi = ImageVector.Builder(
            name = "CellWifi",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(312f, 880f)
                quadTo(292f, 880f, 284.5f, 861.5f)
                quadTo(277f, 843f, 291f, 829f)
                lineTo(829f, 291f)
                quadTo(843f, 277f, 861.5f, 284.5f)
                quadTo(880f, 292f, 880f, 312f)
                lineTo(880f, 835f)
                quadTo(880f, 854f, 867f, 867f)
                quadTo(854f, 880f, 835f, 880f)
                lineTo(312f, 880f)
                close()
                moveTo(727f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 385f)
                lineTo(727f, 478f)
                lineTo(727f, 820f)
                close()
                moveTo(442f, 474f)
                quadTo(417f, 474f, 401f, 457.5f)
                quadTo(385f, 441f, 385f, 417f)
                quadTo(385f, 392f, 401f, 376f)
                quadTo(417f, 360f, 442f, 360f)
                quadTo(466f, 360f, 482.5f, 376f)
                quadTo(499f, 392f, 499f, 417f)
                quadTo(499f, 441f, 482.5f, 457.5f)
                quadTo(466f, 474f, 442f, 474f)
                close()
                moveTo(442f, 300f)
                quadTo(404f, 300f, 372.5f, 314f)
                quadTo(341f, 328f, 315f, 351f)
                quadTo(306f, 359f, 293.5f, 359f)
                quadTo(281f, 359f, 273f, 351f)
                quadTo(264f, 342f, 264f, 329f)
                quadTo(264f, 316f, 274f, 307f)
                quadTo(307f, 276f, 350.5f, 258f)
                quadTo(394f, 240f, 442f, 240f)
                quadTo(490f, 240f, 533.5f, 258f)
                quadTo(577f, 276f, 610f, 307f)
                quadTo(620f, 316f, 620f, 329f)
                quadTo(620f, 342f, 611f, 351f)
                quadTo(603f, 359f, 590.5f, 359f)
                quadTo(578f, 359f, 569f, 351f)
                quadTo(543f, 328f, 511.5f, 314f)
                quadTo(480f, 300f, 442f, 300f)
                close()
                moveTo(442f, 180f)
                quadTo(383f, 180f, 328.5f, 201.5f)
                quadTo(274f, 223f, 229f, 262f)
                quadTo(219f, 270f, 206.5f, 271f)
                quadTo(194f, 272f, 185f, 263f)
                quadTo(176f, 254f, 177f, 240.5f)
                quadTo(178f, 227f, 188f, 218f)
                quadTo(239f, 171f, 306f, 145.5f)
                quadTo(373f, 120f, 442f, 120f)
                quadTo(511f, 120f, 578f, 145.5f)
                quadTo(645f, 171f, 696f, 218f)
                quadTo(706f, 227f, 707f, 240.5f)
                quadTo(708f, 254f, 699f, 263f)
                quadTo(690f, 272f, 677.5f, 271f)
                quadTo(665f, 270f, 655f, 262f)
                quadTo(610f, 223f, 555.5f, 201.5f)
                quadTo(501f, 180f, 442f, 180f)
                close()
            }
        }.build()
        return _CellWifi!!
    }

@Suppress("ObjectPropertyName")
private var _CellWifi: ImageVector? = null
