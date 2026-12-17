package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.KeyVertical: ImageVector
    get() {
        if (_KeyVertical != null) {
            return _KeyVertical!!
        }
        _KeyVertical = ImageVector.Builder(
            name = "KeyVertical",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(572.5f, 371.5f)
                quadTo(610f, 334f, 610f, 280f)
                quadTo(610f, 226f, 572.5f, 188.5f)
                quadTo(535f, 151f, 481f, 151f)
                quadTo(427f, 151f, 389.5f, 188.5f)
                quadTo(352f, 226f, 352f, 280f)
                quadTo(352f, 334f, 389.5f, 371.5f)
                quadTo(427f, 409f, 481f, 409f)
                quadTo(535f, 409f, 572.5f, 371.5f)
                close()
                moveTo(472f, 906f)
                quadTo(467f, 904f, 462f, 899f)
                lineTo(358f, 795f)
                quadTo(353f, 790f, 351f, 785f)
                quadTo(349f, 780f, 349f, 774f)
                quadTo(349f, 768f, 351f, 763f)
                quadTo(353f, 758f, 358f, 753f)
                lineTo(421f, 690f)
                lineTo(358f, 627f)
                quadTo(353f, 622f, 351f, 617f)
                quadTo(349f, 612f, 349f, 606f)
                quadTo(349f, 600f, 351f, 595f)
                quadTo(353f, 590f, 358f, 585f)
                lineTo(408f, 535f)
                lineTo(408f, 503f)
                quadTo(333f, 484f, 287f, 422.5f)
                quadTo(241f, 361f, 241f, 280f)
                quadTo(241f, 180f, 311f, 110f)
                quadTo(381f, 40f, 481f, 40f)
                quadTo(581f, 40f, 651f, 110f)
                quadTo(721f, 180f, 721f, 280f)
                quadTo(721f, 365f, 674.5f, 422.5f)
                quadTo(628f, 480f, 556f, 503f)
                lineTo(556f, 835f)
                quadTo(556f, 841f, 554f, 846f)
                quadTo(552f, 851f, 547f, 856f)
                lineTo(504f, 899f)
                quadTo(499f, 904f, 494f, 906f)
                quadTo(489f, 908f, 483f, 908f)
                quadTo(477f, 908f, 472f, 906f)
                close()
            }
        }.build()
        return _KeyVertical!!
    }

@Suppress("ObjectPropertyName")
private var _KeyVertical: ImageVector? = null
