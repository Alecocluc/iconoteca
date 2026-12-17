package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.NestCamOutdoor: ImageVector
    get() {
        if (_NestCamOutdoor != null) {
            return _NestCamOutdoor!!
        }
        _NestCamOutdoor = ImageVector.Builder(
            name = "NestCamOutdoor",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(576f, 771f)
                quadTo(554f, 797f, 521.5f, 800.5f)
                quadTo(489f, 804f, 463f, 782f)
                lineTo(294f, 641f)
                quadTo(268f, 620f, 249f, 593f)
                quadTo(230f, 566f, 218f, 535f)
                quadTo(207f, 547f, 192f, 553.5f)
                quadTo(177f, 560f, 160f, 560f)
                lineTo(80f, 560f)
                lineTo(80f, 240f)
                lineTo(160f, 240f)
                quadTo(189f, 240f, 211.5f, 258f)
                quadTo(234f, 276f, 239f, 305f)
                quadTo(277f, 247f, 337f, 213.5f)
                quadTo(397f, 180f, 466f, 180f)
                quadTo(511f, 180f, 551.5f, 196f)
                quadTo(592f, 212f, 626f, 241f)
                lineTo(796f, 382f)
                quadTo(822f, 403f, 824.5f, 435.5f)
                quadTo(827f, 468f, 806f, 494f)
                lineTo(576f, 771f)
                close()
                moveTo(260f, 442f)
                quadTo(260f, 487f, 279f, 526f)
                quadTo(298f, 565f, 332f, 594f)
                lineTo(517f, 748f)
                lineTo(772f, 441f)
                lineTo(588f, 287f)
                quadTo(561.24f, 264.07f, 528.9f, 252.04f)
                quadTo(496.57f, 240f, 462f, 240f)
                quadTo(378f, 240f, 319.55f, 298.68f)
                quadTo(261.1f, 357.36f, 260f, 442f)
                close()
                moveTo(516f, 494f)
                close()
            }
        }.build()
        return _NestCamOutdoor!!
    }

@Suppress("ObjectPropertyName")
private var _NestCamOutdoor: ImageVector? = null
