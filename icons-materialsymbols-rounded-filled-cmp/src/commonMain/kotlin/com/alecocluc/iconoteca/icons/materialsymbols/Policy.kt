package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Policy: ImageVector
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
                moveTo(470.5f, 876f)
                quadTo(466f, 875f, 461f, 873f)
                quadTo(323f, 826f, 241.5f, 704.5f)
                quadTo(160f, 583f, 160f, 438f)
                lineTo(160f, 242f)
                quadTo(160f, 223f, 171f, 207.5f)
                quadTo(182f, 192f, 199f, 185f)
                lineTo(459f, 88f)
                quadTo(470f, 84f, 480f, 84f)
                quadTo(490f, 84f, 501f, 88f)
                lineTo(761f, 185f)
                quadTo(778f, 192f, 789f, 207.5f)
                quadTo(800f, 223f, 800f, 242f)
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
                quadTo(655f, 783f, 608.5f, 817f)
                quadTo(562f, 851f, 499f, 873f)
                quadTo(494f, 875f, 489.5f, 876f)
                quadTo(485f, 877f, 480f, 877f)
                quadTo(475f, 877f, 470.5f, 876f)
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
