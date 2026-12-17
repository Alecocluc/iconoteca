package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.WrapText: ImageVector
    get() {
        if (_WrapText != null) {
            return _WrapText!!
        }
        _WrapText = ImageVector.Builder(
            name = "WrapText",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(190f, 490f)
                quadTo(177.25f, 490f, 168.63f, 481.32f)
                quadTo(160f, 472.65f, 160f, 459.82f)
                quadTo(160f, 447f, 168.63f, 438.5f)
                quadTo(177.25f, 430f, 190f, 430f)
                lineTo(695f, 430f)
                quadTo(755f, 430f, 797.5f, 472.5f)
                quadTo(840f, 515f, 840f, 575f)
                quadTo(840f, 635f, 797.5f, 678f)
                quadTo(755f, 721f, 695f, 721f)
                lineTo(554f, 721f)
                lineTo(600f, 766f)
                quadTo(609f, 774f, 608.63f, 786.29f)
                quadTo(608.25f, 798.57f, 600f, 807.79f)
                quadTo(591f, 817f, 578.5f, 817f)
                quadTo(566f, 817f, 557f, 808f)
                lineTo(461f, 711f)
                quadTo(456f, 706f, 454f, 700.87f)
                quadTo(452f, 695.73f, 452f, 689.87f)
                quadTo(452f, 684f, 454f, 679f)
                quadTo(456f, 674f, 461f, 669f)
                lineTo(558f, 571f)
                quadTo(566.8f, 562f, 578.9f, 562f)
                quadTo(591f, 562f, 600f, 570.84f)
                quadTo(608.25f, 579.68f, 608.63f, 591.84f)
                quadTo(609f, 604f, 601f, 613f)
                lineTo(554f, 661f)
                lineTo(695f, 661f)
                quadTo(730.21f, 661f, 755.11f, 635.5f)
                quadTo(780f, 610f, 780f, 574.85f)
                quadTo(780f, 539.7f, 755.11f, 514.85f)
                quadTo(730.21f, 490f, 695f, 490f)
                lineTo(190f, 490f)
                close()
                moveTo(190f, 721f)
                quadTo(177.25f, 721f, 168.63f, 712.32f)
                quadTo(160f, 703.65f, 160f, 690.82f)
                quadTo(160f, 678f, 168.63f, 669.5f)
                quadTo(177.25f, 661f, 190f, 661f)
                lineTo(330f, 661f)
                quadTo(342.75f, 661f, 351.38f, 669.68f)
                quadTo(360f, 678.35f, 360f, 691.18f)
                quadTo(360f, 704f, 351.38f, 712.5f)
                quadTo(342.75f, 721f, 330f, 721f)
                lineTo(190f, 721f)
                close()
                moveTo(190f, 260f)
                quadTo(177.25f, 260f, 168.63f, 251.32f)
                quadTo(160f, 242.65f, 160f, 229.82f)
                quadTo(160f, 217f, 168.63f, 208.5f)
                quadTo(177.25f, 200f, 190f, 200f)
                lineTo(770f, 200f)
                quadTo(782.75f, 200f, 791.38f, 208.68f)
                quadTo(800f, 217.35f, 800f, 230.18f)
                quadTo(800f, 243f, 791.38f, 251.5f)
                quadTo(782.75f, 260f, 770f, 260f)
                lineTo(190f, 260f)
                close()
            }
        }.build()
        return _WrapText!!
    }

@Suppress("ObjectPropertyName")
private var _WrapText: ImageVector? = null
