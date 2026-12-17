package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.QueryStats: ImageVector
    get() {
        if (_QueryStats != null) {
            return _QueryStats!!
        }
        _QueryStats = ImageVector.Builder(
            name = "QueryStats",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(89f, 548f)
                lineTo(40f, 512f)
                lineTo(233f, 202f)
                lineTo(358f, 348f)
                lineTo(523f, 80f)
                lineTo(648f, 266f)
                lineTo(791f, 40f)
                lineTo(839f, 75f)
                lineTo(649f, 376f)
                lineTo(525f, 192f)
                lineTo(366f, 450f)
                lineTo(241f, 304f)
                lineTo(89f, 548f)
                close()
                moveTo(583f, 740f)
                quadTo(631f, 740f, 665.5f, 706.5f)
                quadTo(700f, 673f, 700f, 625f)
                quadTo(700f, 576f, 666f, 542f)
                quadTo(632f, 508f, 583f, 508f)
                quadTo(535f, 508f, 501.5f, 542.5f)
                quadTo(468f, 577f, 468f, 625f)
                quadTo(468f, 673f, 501.5f, 706.5f)
                quadTo(535f, 740f, 583f, 740f)
                close()
                moveTo(797f, 880f)
                lineTo(685f, 768f)
                quadTo(663f, 783f, 637.5f, 791.5f)
                quadTo(612f, 800f, 583f, 800f)
                quadTo(510f, 800f, 459f, 749f)
                quadTo(408f, 698f, 408f, 625f)
                quadTo(408f, 552f, 459f, 500f)
                quadTo(510f, 448f, 583f, 448f)
                quadTo(657f, 448f, 708.5f, 499.5f)
                quadTo(760f, 551f, 760f, 625f)
                quadTo(760f, 654f, 751.5f, 679.5f)
                quadTo(743f, 705f, 727f, 727f)
                lineTo(839f, 838f)
                lineTo(797f, 880f)
                close()
            }
        }.build()
        return _QueryStats!!
    }

@Suppress("ObjectPropertyName")
private var _QueryStats: ImageVector? = null
