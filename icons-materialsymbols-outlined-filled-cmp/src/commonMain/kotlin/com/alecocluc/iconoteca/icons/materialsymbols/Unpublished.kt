package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Unpublished: ImageVector
    get() {
        if (_Unpublished != null) {
            return _Unpublished!!
        }
        _Unpublished = ImageVector.Builder(
            name = "Unpublished",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(833f, 919f)
                lineTo(718f, 804f)
                quadTo(668f, 840f, 608f, 860f)
                quadTo(548f, 880f, 480f, 880f)
                quadTo(395f, 880f, 322f, 849.5f)
                quadTo(249f, 819f, 195f, 765f)
                quadTo(141f, 711f, 110.5f, 638f)
                quadTo(80f, 565f, 80f, 480f)
                quadTo(80f, 412f, 100f, 352f)
                quadTo(120f, 292f, 156f, 242f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(876f, 876f)
                lineTo(833f, 919f)
                close()
                moveTo(804f, 718f)
                lineTo(585f, 498f)
                lineTo(704f, 379f)
                lineTo(658f, 334f)
                lineTo(539f, 453f)
                lineTo(242f, 156f)
                quadTo(292f, 120f, 352f, 100f)
                quadTo(412f, 80f, 480f, 80f)
                quadTo(564f, 80f, 637f, 111f)
                quadTo(710f, 142f, 764f, 196f)
                quadTo(818f, 250f, 849f, 323f)
                quadTo(880f, 396f, 880f, 480f)
                quadTo(880f, 548f, 860f, 608f)
                quadTo(840f, 668f, 804f, 718f)
                close()
                moveTo(421f, 662f)
                lineTo(499f, 584f)
                lineTo(453f, 539f)
                lineTo(421f, 571f)
                lineTo(301f, 451f)
                lineTo(256f, 496f)
                lineTo(421f, 662f)
                close()
            }
        }.build()
        return _Unpublished!!
    }

@Suppress("ObjectPropertyName")
private var _Unpublished: ImageVector? = null
