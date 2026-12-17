package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Pinboard: ImageVector
    get() {
        if (_Pinboard != null) {
            return _Pinboard!!
        }
        _Pinboard = ImageVector.Builder(
            name = "Pinboard",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(820f, 800f)
                lineTo(521f, 800f)
                quadTo(508.25f, 800f, 499.63f, 791.32f)
                quadTo(491f, 782.65f, 491f, 769.82f)
                quadTo(491f, 757f, 499.63f, 748.5f)
                quadTo(508.25f, 740f, 521f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(110f, 220f)
                quadTo(97.25f, 220f, 88.63f, 211.32f)
                quadTo(80f, 202.65f, 80f, 189.82f)
                quadTo(80f, 177f, 88.63f, 168.5f)
                quadTo(97.25f, 160f, 110f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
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
        return _Pinboard!!
    }

@Suppress("ObjectPropertyName")
private var _Pinboard: ImageVector? = null
