package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.BrandAwareness: ImageVector
    get() {
        if (_BrandAwareness != null) {
            return _BrandAwareness!!
        }
        _BrandAwareness = ImageVector.Builder(
            name = "BrandAwareness",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(770f, 508f)
                lineTo(685f, 508f)
                quadTo(672f, 508f, 663.5f, 499.5f)
                quadTo(655f, 491f, 655f, 478f)
                quadTo(655f, 465f, 663.5f, 456.5f)
                quadTo(672f, 448f, 685f, 448f)
                lineTo(770f, 448f)
                quadTo(783f, 448f, 791.5f, 456.5f)
                quadTo(800f, 465f, 800f, 478f)
                quadTo(800f, 491f, 791.5f, 499.5f)
                quadTo(783f, 508f, 770f, 508f)
                close()
                moveTo(586f, 689f)
                quadTo(593f, 679f, 605f, 676.5f)
                quadTo(617f, 674f, 627f, 682f)
                lineTo(699f, 736f)
                quadTo(709f, 743f, 710.5f, 754.5f)
                quadTo(712f, 766f, 705f, 776f)
                quadTo(698f, 786f, 686f, 788.5f)
                quadTo(674f, 791f, 664f, 783f)
                lineTo(592f, 729f)
                quadTo(582f, 722f, 580.5f, 710.5f)
                quadTo(579f, 699f, 586f, 689f)
                close()
                moveTo(699f, 224f)
                lineTo(626f, 278f)
                quadTo(616f, 286f, 604.5f, 283.5f)
                quadTo(593f, 281f, 586f, 271f)
                quadTo(579f, 261f, 580.5f, 249.5f)
                quadTo(582f, 238f, 592f, 231f)
                lineTo(665f, 177f)
                quadTo(675f, 169f, 686.5f, 171.5f)
                quadTo(698f, 174f, 705f, 184f)
                quadTo(712f, 194f, 710.5f, 205.5f)
                quadTo(709f, 217f, 699f, 224f)
                close()
                moveTo(280f, 600f)
                lineTo(150f, 600f)
                quadTo(137f, 600f, 128.5f, 591.5f)
                quadTo(120f, 583f, 120f, 570f)
                lineTo(120f, 390f)
                quadTo(120f, 377f, 128.5f, 368.5f)
                quadTo(137f, 360f, 150f, 360f)
                lineTo(280f, 360f)
                lineTo(429f, 211f)
                quadTo(443f, 197f, 461.5f, 204.5f)
                quadTo(480f, 212f, 480f, 232f)
                lineTo(480f, 728f)
                quadTo(480f, 748f, 461.5f, 755.5f)
                quadTo(443f, 763f, 429f, 749f)
                lineTo(280f, 600f)
                close()
                moveTo(420f, 312f)
                lineTo(307f, 420f)
                lineTo(180f, 420f)
                lineTo(180f, 540f)
                lineTo(307f, 540f)
                lineTo(420f, 649f)
                lineTo(420f, 312f)
                close()
                moveTo(298f, 480f)
                close()
            }
        }.build()
        return _BrandAwareness!!
    }

@Suppress("ObjectPropertyName")
private var _BrandAwareness: ImageVector? = null
