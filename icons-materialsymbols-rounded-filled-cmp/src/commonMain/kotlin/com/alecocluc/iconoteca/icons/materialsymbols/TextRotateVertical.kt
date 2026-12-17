package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TextRotateVertical: ImageVector
    get() {
        if (_TextRotateVertical != null) {
            return _TextRotateVertical!!
        }
        _TextRotateVertical = ImageVector.Builder(
            name = "TextRotateVertical",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(555f, 518f)
                lineTo(517f, 623f)
                quadTo(514f, 631f, 507.5f, 635.5f)
                quadTo(501f, 640f, 493f, 640f)
                quadTo(479f, 640f, 471.5f, 629f)
                quadTo(464f, 618f, 469f, 605f)
                lineTo(614f, 218f)
                quadTo(617f, 210f, 624.5f, 205f)
                quadTo(632f, 200f, 640f, 200f)
                lineTo(660f, 200f)
                quadTo(668f, 200f, 675.5f, 205f)
                quadTo(683f, 210f, 686f, 218f)
                lineTo(831f, 606f)
                quadTo(836f, 619f, 828.5f, 629.5f)
                quadTo(821f, 640f, 807f, 640f)
                quadTo(799f, 640f, 792.5f, 635.5f)
                quadTo(786f, 631f, 783f, 623f)
                lineTo(745f, 518f)
                lineTo(555f, 518f)
                close()
                moveTo(570f, 474f)
                lineTo(730f, 474f)
                lineTo(652f, 252f)
                lineTo(648f, 252f)
                lineTo(570f, 474f)
                close()
                moveTo(196f, 683f)
                lineTo(196f, 150f)
                quadTo(196f, 137f, 204.5f, 128.5f)
                quadTo(213f, 120f, 226f, 120f)
                quadTo(239f, 120f, 247.5f, 128.5f)
                quadTo(256f, 137f, 256f, 150f)
                lineTo(256f, 683f)
                lineTo(289f, 652f)
                quadTo(298f, 644f, 310f, 644f)
                quadTo(322f, 644f, 331f, 653f)
                quadTo(340f, 662f, 340f, 674f)
                quadTo(340f, 686f, 331f, 695f)
                lineTo(247f, 779f)
                quadTo(238f, 788f, 226f, 788f)
                quadTo(214f, 788f, 205f, 779f)
                lineTo(121f, 695f)
                quadTo(112f, 686f, 112.5f, 673.5f)
                quadTo(113f, 661f, 122f, 652f)
                quadTo(130f, 644f, 142f, 644f)
                quadTo(154f, 644f, 163f, 652f)
                lineTo(196f, 683f)
                close()
            }
        }.build()
        return _TextRotateVertical!!
    }

@Suppress("ObjectPropertyName")
private var _TextRotateVertical: ImageVector? = null
