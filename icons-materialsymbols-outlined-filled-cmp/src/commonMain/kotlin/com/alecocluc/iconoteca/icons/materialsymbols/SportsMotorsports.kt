package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SportsMotorsports: ImageVector
    get() {
        if (_SportsMotorsports != null) {
            return _SportsMotorsports!!
        }
        _SportsMotorsports = ImageVector.Builder(
            name = "SportsMotorsports",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(568f, 740f)
                lineTo(183f, 740f)
                quadTo(163f, 740f, 150.5f, 727.5f)
                quadTo(138f, 715f, 138f, 695f)
                quadTo(138f, 660f, 140.5f, 637.5f)
                quadTo(143f, 615f, 146f, 597f)
                lineTo(416f, 597f)
                quadTo(474f, 597f, 514f, 556.5f)
                quadTo(554f, 516f, 554f, 456f)
                quadTo(554f, 411f, 535.5f, 375.5f)
                quadTo(517f, 340f, 466f, 321f)
                lineTo(345f, 276f)
                quadTo(399f, 247f, 448f, 233.5f)
                quadTo(497f, 220f, 553f, 220f)
                quadTo(663f, 220f, 741.5f, 294f)
                quadTo(820f, 368f, 820f, 478f)
                quadTo(820f, 585f, 747f, 662.5f)
                quadTo(674f, 740f, 568f, 740f)
                close()
                moveTo(153f, 537f)
                quadTo(171f, 468f, 204f, 413f)
                quadTo(237f, 358f, 287f, 314f)
                lineTo(441f, 378f)
                quadTo(467f, 387f, 480.5f, 407f)
                quadTo(494f, 427f, 494f, 456f)
                quadTo(494f, 490f, 470.5f, 513.5f)
                quadTo(447f, 537f, 410f, 537f)
                lineTo(153f, 537f)
                close()
            }
        }.build()
        return _SportsMotorsports!!
    }

@Suppress("ObjectPropertyName")
private var _SportsMotorsports: ImageVector? = null
