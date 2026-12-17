package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Policy: ImageVector
    get() {
        if (_Policy != null) {
            return _Policy!!
        }
        _Policy = ImageVector.Builder(
            name = "Policy",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(340f, 845f, 250f, 717.5f)
                quadTo(160f, 590f, 160f, 438f)
                lineTo(160f, 200f)
                lineTo(480f, 80f)
                lineTo(800f, 200f)
                lineTo(800f, 438f)
                quadTo(800f, 502f, 782f, 563.5f)
                quadTo(764f, 625f, 731f, 681f)
                lineTo(604f, 558f)
                quadTo(617f, 541f, 623f, 520f)
                quadTo(629f, 499f, 629f, 478f)
                quadTo(629f, 415f, 585.5f, 371.5f)
                quadTo(542f, 328f, 480f, 328f)
                quadTo(418f, 328f, 374.5f, 371.5f)
                quadTo(331f, 415f, 331f, 478f)
                quadTo(331f, 540f, 374.5f, 583f)
                quadTo(418f, 626f, 480f, 626f)
                quadTo(502f, 626f, 523f, 619f)
                quadTo(544f, 612f, 563f, 601f)
                lineTo(697f, 731f)
                quadTo(652f, 788f, 599f, 825.5f)
                quadTo(546f, 863f, 480f, 880f)
                close()
                moveTo(417f, 540.5f)
                quadTo(391f, 515f, 391f, 478f)
                quadTo(391f, 440f, 417f, 414f)
                quadTo(443f, 388f, 480f, 388f)
                quadTo(517f, 388f, 543f, 414f)
                quadTo(569f, 440f, 569f, 478f)
                quadTo(569f, 515f, 543f, 540.5f)
                quadTo(517f, 566f, 480f, 566f)
                quadTo(443f, 566f, 417f, 540.5f)
                close()
            }
        }.build()
        return _Policy!!
    }

@Suppress("ObjectPropertyName")
private var _Policy: ImageVector? = null
