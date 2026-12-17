package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.PinboardUnread: ImageVector
    get() {
        if (_PinboardUnread != null) {
            return _PinboardUnread!!
        }
        _PinboardUnread = ImageVector.Builder(
            name = "PinboardUnread",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(652f, 267.88f)
                quadTo(620f, 235.76f, 620f, 189.88f)
                quadTo(620f, 144f, 652.12f, 112f)
                quadTo(684.24f, 80f, 730.12f, 80f)
                quadTo(776f, 80f, 808f, 112.12f)
                quadTo(840f, 144.24f, 840f, 190.12f)
                quadTo(840f, 236f, 807.88f, 268f)
                quadTo(775.76f, 300f, 729.88f, 300f)
                quadTo(684f, 300f, 652f, 267.88f)
                close()
                moveTo(542f, 220f)
                lineTo(110f, 220f)
                quadTo(97.25f, 220f, 88.63f, 211.32f)
                quadTo(80f, 202.65f, 80f, 189.82f)
                quadTo(80f, 177f, 88.63f, 168.5f)
                quadTo(97.25f, 160f, 110f, 160f)
                lineTo(542f, 160f)
                quadTo(540f, 168f, 540f, 174.95f)
                lineTo(540f, 205f)
                quadTo(540f, 212f, 542f, 220f)
                close()
                moveTo(521f, 800f)
                quadTo(508.25f, 800f, 499.63f, 791.32f)
                quadTo(491f, 782.65f, 491f, 769.82f)
                quadTo(491f, 757f, 499.63f, 748.5f)
                quadTo(508.25f, 740f, 521f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 357f)
                quadTo(837f, 347f, 852.36f, 334.38f)
                quadTo(867.71f, 321.77f, 880f, 306f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(521f, 800f)
                close()
                moveTo(232.5f, 871.37f)
                quadTo(224f, 862.75f, 224f, 850f)
                lineTo(224f, 677f)
                lineTo(93f, 677f)
                quadTo(75.62f, 677f, 67.31f, 662f)
                quadTo(59f, 647f, 67f, 632f)
                lineTo(142f, 498f)
                lineTo(142f, 386f)
                lineTo(110f, 386f)
                quadTo(97.25f, 386f, 88.63f, 377.32f)
                quadTo(80f, 368.65f, 80f, 355.82f)
                quadTo(80f, 343f, 88.63f, 334.5f)
                quadTo(97.25f, 326f, 110f, 326f)
                lineTo(398f, 326f)
                quadTo(410.75f, 326f, 419.38f, 334.68f)
                quadTo(428f, 343.35f, 428f, 356.18f)
                quadTo(428f, 369f, 419.38f, 377.5f)
                quadTo(410.75f, 386f, 398f, 386f)
                lineTo(366f, 386f)
                lineTo(366f, 498f)
                lineTo(441f, 632f)
                quadTo(449f, 647f, 440.69f, 662f)
                quadTo(432.38f, 677f, 415f, 677f)
                lineTo(284f, 677f)
                lineTo(284f, 850f)
                quadTo(284f, 862.75f, 275.32f, 871.37f)
                quadTo(266.65f, 880f, 253.82f, 880f)
                quadTo(241f, 880f, 232.5f, 871.37f)
                close()
                moveTo(144f, 617f)
                lineTo(363f, 617f)
                lineTo(306f, 515f)
                lineTo(306f, 386f)
                lineTo(202f, 386f)
                lineTo(202f, 515f)
                lineTo(144f, 617f)
                close()
                moveTo(254f, 617f)
                close()
            }
        }.build()
        return _PinboardUnread!!
    }

@Suppress("ObjectPropertyName")
private var _PinboardUnread: ImageVector? = null
