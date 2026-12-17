package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.WavingHand: ImageVector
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
                moveTo(40f, 271f)
                quadTo(40f, 175f, 107.5f, 107.5f)
                quadTo(175f, 40f, 271f, 40f)
                lineTo(270f, 100f)
                quadTo(199f, 100f, 149.5f, 149.5f)
                quadTo(100f, 199f, 100f, 270f)
                lineTo(40f, 271f)
                close()
                moveTo(195f, 761f)
                quadTo(104f, 670f, 103.5f, 543f)
                quadTo(103f, 416f, 194f, 325f)
                lineTo(282f, 237f)
                lineTo(315f, 270f)
                quadTo(336f, 291f, 336.5f, 320f)
                quadTo(337f, 349f, 315f, 371f)
                lineTo(269f, 417f)
                quadTo(260f, 426f, 260f, 438f)
                quadTo(260f, 450f, 269f, 459f)
                lineTo(281f, 472f)
                quadTo(308f, 499f, 308f, 537.5f)
                quadTo(308f, 576f, 281f, 603f)
                lineTo(261f, 623f)
                lineTo(295f, 657f)
                lineTo(315f, 637f)
                quadTo(356f, 596f, 356f, 538f)
                quadTo(356f, 480f, 315f, 439f)
                lineTo(348f, 405f)
                quadTo(369f, 384f, 378f, 357.5f)
                quadTo(387f, 331f, 382f, 306f)
                lineTo(549f, 139f)
                quadTo(558f, 130f, 570.5f, 130f)
                quadTo(583f, 130f, 592f, 139f)
                quadTo(601f, 148f, 601f, 160.5f)
                quadTo(601f, 173f, 592f, 182f)
                lineTo(373f, 401f)
                lineTo(434f, 462f)
                lineTo(710f, 187f)
                quadTo(719f, 178f, 731f, 178f)
                quadTo(743f, 178f, 752f, 187f)
                quadTo(761f, 196f, 761f, 208f)
                quadTo(761f, 220f, 752f, 229f)
                lineTo(477f, 504f)
                lineTo(538f, 566f)
                lineTo(785f, 319f)
                quadTo(794f, 310f, 806.5f, 310f)
                quadTo(819f, 310f, 828f, 319f)
                quadTo(837f, 328f, 837f, 340f)
                quadTo(837f, 352f, 828f, 361f)
                lineTo(581f, 608f)
                lineTo(642f, 670f)
                lineTo(831f, 481f)
                quadTo(840f, 472f, 852.5f, 472f)
                quadTo(865f, 472f, 874f, 481f)
                quadTo(883f, 490f, 883f, 502f)
                quadTo(883f, 514f, 874f, 523f)
                lineTo(633f, 764f)
                quadTo(542f, 855f, 414.5f, 854f)
                quadTo(287f, 853f, 195f, 761f)
                close()
                moveTo(689f, 920f)
                lineTo(690f, 860f)
                quadTo(761f, 860f, 810.5f, 810.5f)
                quadTo(860f, 761f, 860f, 690f)
                lineTo(920f, 689f)
                quadTo(920f, 785f, 852.5f, 852.5f)
                quadTo(785f, 920f, 689f, 920f)
                close()
            }
        }.build()
        return _WavingHand!!
    }

@Suppress("ObjectPropertyName")
private var _WavingHand: ImageVector? = null
