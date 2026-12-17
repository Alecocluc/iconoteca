package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.StressManagement: ImageVector
    get() {
        if (_StressManagement != null) {
            return _StressManagement!!
        }
        _StressManagement = ImageVector.Builder(
            name = "StressManagement",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 650f)
                quadTo(548f, 650f, 631.5f, 622.5f)
                quadTo(715f, 595f, 880f, 520f)
                lineTo(880f, 503f)
                quadTo(880f, 452f, 839f, 421f)
                quadTo(798f, 390f, 749f, 404f)
                quadTo(732f, 409f, 714.5f, 416f)
                quadTo(697f, 423f, 668f, 434f)
                quadTo(607f, 460f, 565f, 470f)
                quadTo(523f, 480f, 480f, 480f)
                quadTo(435f, 480f, 393f, 469.5f)
                quadTo(351f, 459f, 287f, 433f)
                quadTo(263f, 423f, 245.5f, 416.5f)
                quadTo(228f, 410f, 212f, 405f)
                quadTo(163f, 389f, 121.5f, 420f)
                quadTo(80f, 451f, 80f, 503f)
                lineTo(80f, 517f)
                quadTo(211f, 584f, 310f, 617f)
                quadTo(409f, 650f, 480f, 650f)
                close()
                moveTo(480f, 880f)
                quadTo(624f, 880f, 731.5f, 798f)
                quadTo(839f, 716f, 870f, 589f)
                quadTo(736f, 653f, 645.5f, 681.5f)
                quadTo(555f, 710f, 480f, 710f)
                quadTo(403f, 710f, 305f, 679f)
                quadTo(207f, 648f, 89f, 587f)
                quadTo(117f, 719f, 222f, 799.5f)
                quadTo(327f, 880f, 480f, 880f)
                close()
                moveTo(367f, 353f)
                quadTo(320f, 306f, 320f, 240f)
                quadTo(320f, 174f, 367f, 127f)
                quadTo(414f, 80f, 480f, 80f)
                quadTo(546f, 80f, 593f, 127f)
                quadTo(640f, 174f, 640f, 240f)
                quadTo(640f, 306f, 593f, 353f)
                quadTo(546f, 400f, 480f, 400f)
                quadTo(414f, 400f, 367f, 353f)
                close()
            }
        }.build()
        return _StressManagement!!
    }

@Suppress("ObjectPropertyName")
private var _StressManagement: ImageVector? = null
