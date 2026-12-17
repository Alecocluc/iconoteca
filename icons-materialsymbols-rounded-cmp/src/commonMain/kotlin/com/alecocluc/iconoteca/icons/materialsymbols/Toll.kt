package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Toll: ImageVector
    get() {
        if (_Toll != null) {
            return _Toll!!
        }
        _Toll = ImageVector.Builder(
            name = "Toll",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(373f, 707f)
                quadTo(280f, 614f, 280f, 480f)
                quadTo(280f, 346f, 373f, 253f)
                quadTo(466f, 160f, 600f, 160f)
                quadTo(734f, 160f, 827f, 253f)
                quadTo(920f, 346f, 920f, 480f)
                quadTo(920f, 614f, 827f, 707f)
                quadTo(734f, 800f, 600f, 800f)
                quadTo(466f, 800f, 373f, 707f)
                close()
                moveTo(260f, 781f)
                quadTo(161f, 755f, 100.5f, 670.5f)
                quadTo(40f, 586f, 40f, 480f)
                quadTo(40f, 374f, 100.5f, 289.5f)
                quadTo(161f, 205f, 260f, 179f)
                quadTo(274f, 175f, 284f, 183.5f)
                quadTo(294f, 192f, 294f, 207f)
                quadTo(294f, 216f, 287.5f, 224f)
                quadTo(281f, 232f, 272f, 235f)
                quadTo(194f, 258f, 147f, 326.5f)
                quadTo(100f, 395f, 100f, 480f)
                quadTo(100f, 565f, 147f, 633.5f)
                quadTo(194f, 702f, 272f, 725f)
                quadTo(281f, 728f, 287.5f, 735.5f)
                quadTo(294f, 743f, 294f, 753f)
                quadTo(294f, 768f, 284f, 776.5f)
                quadTo(274f, 785f, 260f, 781f)
                close()
                moveTo(600f, 480f)
                close()
                moveTo(783.5f, 663.5f)
                quadTo(860f, 587f, 860f, 480f)
                quadTo(860f, 373f, 783.5f, 296.5f)
                quadTo(707f, 220f, 600f, 220f)
                quadTo(493f, 220f, 416.5f, 296.5f)
                quadTo(340f, 373f, 340f, 480f)
                quadTo(340f, 587f, 416.5f, 663.5f)
                quadTo(493f, 740f, 600f, 740f)
                quadTo(707f, 740f, 783.5f, 663.5f)
                close()
            }
        }.build()
        return _Toll!!
    }

@Suppress("ObjectPropertyName")
private var _Toll: ImageVector? = null
