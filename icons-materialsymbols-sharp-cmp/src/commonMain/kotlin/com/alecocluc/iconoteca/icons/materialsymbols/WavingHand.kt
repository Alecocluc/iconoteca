package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.WavingHand: ImageVector
    get() {
        if (_WavingHand != null) {
            return _WavingHand!!
        }
        _WavingHand = ImageVector.Builder(
            name = "WavingHand",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(434f, 462f)
                lineTo(731f, 166f)
                lineTo(773f, 208f)
                lineTo(476f, 505f)
                lineTo(434f, 462f)
                close()
                moveTo(538f, 566f)
                lineTo(807f, 297f)
                lineTo(849f, 340f)
                lineTo(580f, 609f)
                lineTo(538f, 566f)
                close()
                moveTo(195f, 761f)
                quadTo(104f, 670f, 103.5f, 543f)
                quadTo(103f, 416f, 194f, 325f)
                lineTo(316f, 203f)
                lineTo(358f, 245f)
                quadTo(370f, 257f, 377.5f, 273f)
                quadTo(385f, 289f, 386f, 303f)
                lineTo(571f, 117f)
                lineTo(614f, 160f)
                lineTo(389f, 385f)
                lineTo(324f, 450f)
                lineTo(350f, 476f)
                quadTo(392f, 518f, 390.5f, 576.5f)
                quadTo(389f, 635f, 347f, 677f)
                lineTo(340f, 684f)
                lineTo(298f, 641f)
                lineTo(305f, 634f)
                quadTo(330f, 609f, 330.5f, 575.5f)
                quadTo(331f, 542f, 307f, 518f)
                lineTo(238f, 449f)
                lineTo(316f, 373f)
                quadTo(333f, 356f, 333f, 330.5f)
                quadTo(333f, 305f, 316f, 288f)
                lineTo(236f, 368f)
                quadTo(163f, 441f, 163.5f, 543f)
                quadTo(164f, 645f, 237f, 718f)
                quadTo(311f, 792f, 414f, 793.5f)
                quadTo(517f, 795f, 590f, 722f)
                lineTo(853f, 459f)
                lineTo(895f, 502f)
                lineTo(633f, 764f)
                quadTo(542f, 855f, 414f, 853.5f)
                quadTo(286f, 852f, 195f, 761f)
                close()
                moveTo(412f, 544f)
                close()
                moveTo(689f, 920f)
                lineTo(690f, 860f)
                quadTo(761f, 860f, 810.5f, 810.5f)
                quadTo(860f, 761f, 860f, 690f)
                lineTo(920f, 689f)
                quadTo(920f, 785f, 852.5f, 852.5f)
                quadTo(785f, 920f, 689f, 920f)
                close()
                moveTo(40f, 271f)
                quadTo(40f, 175f, 107.5f, 107.5f)
                quadTo(175f, 40f, 271f, 40f)
                lineTo(270f, 100f)
                quadTo(199f, 100f, 149.5f, 149.5f)
                quadTo(100f, 199f, 100f, 270f)
                lineTo(40f, 271f)
                close()
            }
        }.build()
        return _WavingHand!!
    }

@Suppress("ObjectPropertyName")
private var _WavingHand: ImageVector? = null
