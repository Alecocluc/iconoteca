package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.NestEcoLeaf: ImageVector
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
                moveTo(480f, 796f)
                quadTo(421.47f, 796f, 369.74f, 776.5f)
                quadTo(318f, 757f, 276f, 722f)
                lineTo(214f, 783f)
                quadTo(205f, 792f, 193.5f, 792f)
                quadTo(182f, 792f, 173f, 783f)
                quadTo(164f, 774f, 164f, 762.5f)
                quadTo(164f, 751f, 173f, 742f)
                lineTo(234f, 680f)
                quadTo(198.66f, 637.84f, 179.33f, 586.42f)
                quadTo(160f, 535f, 160f, 476f)
                quadTo(160f, 342f, 253f, 249f)
                quadTo(346f, 156f, 480f, 156f)
                lineTo(740f, 156f)
                quadTo(764.75f, 156f, 782.38f, 173.62f)
                quadTo(800f, 191.25f, 800f, 216f)
                lineTo(800f, 476f)
                quadTo(800f, 610f, 707f, 703f)
                quadTo(614f, 796f, 480f, 796f)
                close()
                moveTo(480f, 736f)
                quadTo(588.33f, 736f, 664.17f, 660.17f)
                quadTo(740f, 584.33f, 740f, 476f)
                lineTo(740f, 216f)
                lineTo(480f, 216f)
                quadTo(371.67f, 216f, 295.83f, 291.83f)
                quadTo(220f, 367.67f, 220f, 476f)
                quadTo(220f, 521.74f, 235f, 563.37f)
                quadTo(250f, 605f, 276f, 638f)
                lineTo(493f, 422f)
                quadTo(502f, 413f, 513.5f, 413f)
                quadTo(525f, 413f, 534f, 422f)
                quadTo(543f, 430.8f, 543f, 442.9f)
                quadTo(543f, 455f, 534f, 464f)
                lineTo(318f, 680f)
                quadTo(351f, 706f, 392.63f, 721f)
                quadTo(434.26f, 736f, 480f, 736f)
                close()
                moveTo(480f, 476f)
                close()
            }
        }.build()
        return _NestEcoLeaf!!
    }

@Suppress("ObjectPropertyName")
private var _NestEcoLeaf: ImageVector? = null
