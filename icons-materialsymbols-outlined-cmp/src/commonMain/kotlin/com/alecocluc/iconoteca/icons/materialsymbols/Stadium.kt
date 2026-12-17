package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Stadium: ImageVector
    get() {
        if (_Stadium != null) {
            return _Stadium!!
        }
        _Stadium = ImageVector.Builder(
            name = "Stadium",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(158f, 261f)
                lineTo(158f, 117f)
                lineTo(302f, 189f)
                lineTo(158f, 261f)
                close()
                moveTo(698f, 261f)
                lineTo(698f, 117f)
                lineTo(842f, 189f)
                lineTo(698f, 261f)
                close()
                moveTo(446f, 225f)
                lineTo(446f, 81f)
                lineTo(590f, 153f)
                lineTo(446f, 225f)
                close()
                moveTo(430f, 880f)
                quadTo(354f, 877f, 290f, 866.5f)
                quadTo(226f, 856f, 179.5f, 840f)
                quadTo(133f, 824f, 106.5f, 803.5f)
                quadTo(80f, 783f, 80f, 760f)
                lineTo(80f, 400f)
                quadTo(80f, 375f, 111.5f, 353.5f)
                quadTo(143f, 332f, 197f, 315.5f)
                quadTo(251f, 299f, 324f, 289.5f)
                quadTo(397f, 280f, 480f, 280f)
                quadTo(563f, 280f, 636f, 289.5f)
                quadTo(709f, 299f, 763f, 315.5f)
                quadTo(817f, 332f, 848.5f, 353.5f)
                quadTo(880f, 375f, 880f, 400f)
                lineTo(880f, 760f)
                quadTo(880f, 783f, 853.5f, 803.5f)
                quadTo(827f, 824f, 780.5f, 840f)
                quadTo(734f, 856f, 670f, 866.5f)
                quadTo(606f, 877f, 530f, 880f)
                lineTo(530f, 710f)
                lineTo(430f, 710f)
                lineTo(430f, 880f)
                close()
                moveTo(480f, 460f)
                quadTo(577f, 460f, 652.5f, 445.5f)
                quadTo(728f, 431f, 800f, 402f)
                quadTo(777f, 378f, 692.5f, 359f)
                quadTo(608f, 340f, 480f, 340f)
                quadTo(352f, 340f, 267.5f, 359f)
                quadTo(183f, 378f, 160f, 402f)
                quadTo(232f, 431f, 307.5f, 445.5f)
                quadTo(383f, 460f, 480f, 460f)
                close()
                moveTo(370f, 815f)
                lineTo(370f, 650f)
                lineTo(590f, 650f)
                lineTo(590f, 815f)
                quadTo(670f, 810f, 728.5f, 793.5f)
                quadTo(787f, 777f, 820f, 755f)
                lineTo(820f, 458f)
                quadTo(763f, 484f, 671f, 502f)
                quadTo(579f, 520f, 480f, 520f)
                quadTo(381f, 520f, 289f, 502f)
                quadTo(197f, 484f, 140f, 458f)
                lineTo(140f, 755f)
                quadTo(173f, 777f, 231.5f, 793.5f)
                quadTo(290f, 810f, 370f, 815f)
                close()
                moveTo(480f, 636f)
                close()
            }
        }.build()
        return _Stadium!!
    }

@Suppress("ObjectPropertyName")
private var _Stadium: ImageVector? = null
