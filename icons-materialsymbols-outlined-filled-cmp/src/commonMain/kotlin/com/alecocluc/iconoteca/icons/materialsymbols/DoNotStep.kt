package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DoNotStep: ImageVector
    get() {
        if (_DoNotStep != null) {
            return _DoNotStep!!
        }
        _DoNotStep = ImageVector.Builder(
            name = "DoNotStep",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(713f, 641f)
                lineTo(671f, 599f)
                lineTo(878f, 392f)
                lineTo(920f, 434f)
                lineTo(713f, 641f)
                close()
                moveTo(643f, 571f)
                lineTo(359f, 287f)
                lineTo(566f, 80f)
                lineTo(850f, 364f)
                lineTo(643f, 571f)
                close()
                moveTo(806f, 904f)
                lineTo(558f, 656f)
                lineTo(424f, 790f)
                lineTo(30f, 790f)
                lineTo(30f, 675f)
                quadTo(30f, 652f, 43f, 634.5f)
                quadTo(56f, 617f, 76f, 609f)
                quadTo(93f, 603f, 118.5f, 590f)
                quadTo(144f, 577f, 172f, 554f)
                lineTo(219f, 601f)
                quadTo(224f, 606f, 230f, 606f)
                quadTo(236f, 606f, 241f, 601f)
                quadTo(246f, 596f, 246f, 590f)
                quadTo(246f, 584f, 241f, 579f)
                lineTo(198f, 535f)
                quadTo(206f, 528f, 216f, 518f)
                quadTo(226f, 508f, 235f, 497f)
                lineTo(278f, 540f)
                quadTo(283f, 545f, 289f, 545f)
                quadTo(295f, 545f, 300f, 540f)
                quadTo(304f, 536f, 304.5f, 529.5f)
                quadTo(305f, 523f, 300f, 518f)
                lineTo(255f, 473f)
                quadTo(264f, 462f, 272.5f, 449f)
                quadTo(281f, 436f, 284f, 426f)
                lineTo(336f, 480f)
                quadTo(341f, 485f, 347f, 485f)
                quadTo(353f, 485f, 358f, 480f)
                quadTo(363f, 475f, 363f, 468.5f)
                quadTo(363f, 462f, 359f, 458f)
                lineTo(56f, 155f)
                lineTo(98f, 112f)
                lineTo(848f, 862f)
                lineTo(806f, 904f)
                close()
            }
        }.build()
        return _DoNotStep!!
    }

@Suppress("ObjectPropertyName")
private var _DoNotStep: ImageVector? = null
