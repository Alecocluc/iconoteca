package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.NestEcoLeaf: ImageVector
    get() {
        if (_NestEcoLeaf != null) {
            return _NestEcoLeaf!!
        }
        _NestEcoLeaf = ImageVector.Builder(
            name = "NestEcoLeaf",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(173f, 783f)
                quadTo(164f, 774f, 164f, 762.5f)
                quadTo(164f, 751f, 173f, 742f)
                lineTo(234f, 680f)
                quadTo(199f, 638f, 179.5f, 586.5f)
                quadTo(160f, 535f, 160f, 476f)
                quadTo(160f, 342f, 253f, 249f)
                quadTo(346f, 156f, 480f, 156f)
                lineTo(740f, 156f)
                quadTo(765f, 156f, 782.5f, 173.5f)
                quadTo(800f, 191f, 800f, 216f)
                lineTo(800f, 476f)
                quadTo(800f, 610f, 707f, 703f)
                quadTo(614f, 796f, 480f, 796f)
                quadTo(421f, 796f, 369.5f, 776.5f)
                quadTo(318f, 757f, 276f, 722f)
                lineTo(214f, 783f)
                quadTo(205f, 792f, 193.5f, 792f)
                quadTo(182f, 792f, 173f, 783f)
                close()
                moveTo(331f, 625f)
                quadTo(340f, 634f, 352f, 634f)
                quadTo(364f, 634f, 373f, 625f)
                lineTo(534f, 464f)
                quadTo(543f, 455f, 543f, 443f)
                quadTo(543f, 431f, 534f, 422f)
                quadTo(526f, 414f, 513.5f, 414f)
                quadTo(501f, 414f, 493f, 422f)
                lineTo(331f, 584f)
                quadTo(323f, 592f, 323f, 604.5f)
                quadTo(323f, 617f, 331f, 625f)
                close()
            }
        }.build()
        return _NestEcoLeaf!!
    }

@Suppress("ObjectPropertyName")
private var _NestEcoLeaf: ImageVector? = null
