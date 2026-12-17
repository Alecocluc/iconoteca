package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MobileRotate: ImageVector
    get() {
        if (_MobileRotate != null) {
            return _MobileRotate!!
        }
        _MobileRotate = ImageVector.Builder(
            name = "MobileRotate",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(562f, 815f)
                lineTo(145f, 398f)
                lineTo(403f, 141f)
                lineTo(820f, 558f)
                lineTo(562f, 815f)
                close()
                moveTo(562f, 730f)
                lineTo(734f, 558f)
                lineTo(403f, 226f)
                lineTo(231f, 398f)
                lineTo(562f, 730f)
                close()
                moveTo(478f, 961f)
                quadTo(379f, 961f, 292f, 923.5f)
                quadTo(205f, 886f, 140f, 820.5f)
                quadTo(75f, 755f, 37.5f, 668f)
                quadTo(0f, 581f, 0f, 482f)
                lineTo(60f, 482f)
                quadTo(60f, 562f, 88.5f, 633.5f)
                quadTo(117f, 705f, 167f, 760.5f)
                quadTo(217f, 816f, 285.5f, 851f)
                quadTo(354f, 886f, 433f, 894f)
                lineTo(303f, 764f)
                lineTo(346f, 721f)
                lineTo(574f, 949f)
                quadTo(551f, 956f, 526.5f, 958.5f)
                quadTo(502f, 961f, 478f, 961f)
                close()
                moveTo(900f, 482f)
                quadTo(900f, 402f, 872f, 330.5f)
                quadTo(844f, 259f, 794.5f, 203f)
                quadTo(745f, 147f, 677f, 111.5f)
                quadTo(609f, 76f, 530f, 68f)
                lineTo(658f, 196f)
                lineTo(615f, 239f)
                lineTo(387f, 11f)
                quadTo(410f, 5f, 432.5f, 2.5f)
                quadTo(455f, 0f, 478f, 0f)
                quadTo(578f, 0f, 665.5f, 38f)
                quadTo(753f, 76f, 818.5f, 141.5f)
                quadTo(884f, 207f, 922f, 294.5f)
                quadTo(960f, 382f, 960f, 482f)
                lineTo(900f, 482f)
                close()
                moveTo(483f, 478f)
                close()
                moveTo(379f, 410f)
                quadTo(391f, 410f, 400f, 401f)
                quadTo(409f, 392f, 409f, 380f)
                quadTo(409f, 368f, 400f, 359f)
                quadTo(391f, 350f, 379f, 350f)
                quadTo(367f, 350f, 358f, 359f)
                quadTo(349f, 368f, 349f, 380f)
                quadTo(349f, 392f, 358f, 401f)
                quadTo(367f, 410f, 379f, 410f)
                close()
            }
        }.build()
        return _MobileRotate!!
    }

@Suppress("ObjectPropertyName")
private var _MobileRotate: ImageVector? = null
