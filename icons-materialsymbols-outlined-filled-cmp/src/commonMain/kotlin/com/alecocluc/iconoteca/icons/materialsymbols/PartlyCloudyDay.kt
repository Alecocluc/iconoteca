package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PartlyCloudyDay: ImageVector
    get() {
        if (_PartlyCloudyDay != null) {
            return _PartlyCloudyDay!!
        }
        _PartlyCloudyDay = ImageVector.Builder(
            name = "PartlyCloudyDay",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 780f)
                quadTo(182f, 780f, 141f, 739f)
                quadTo(100f, 698f, 100f, 640f)
                quadTo(100f, 582f, 141f, 541f)
                quadTo(182f, 500f, 240f, 500f)
                quadTo(279f, 500f, 311.5f, 521f)
                quadTo(344f, 542f, 359f, 578f)
                lineTo(377f, 619f)
                lineTo(421f, 619f)
                quadTo(454f, 619f, 477f, 643f)
                quadTo(500f, 667f, 500f, 700f)
                quadTo(500f, 733f, 476.5f, 756.5f)
                quadTo(453f, 780f, 420f, 780f)
                lineTo(240f, 780f)
                close()
                moveTo(558f, 707f)
                quadTo(558f, 646f, 517f, 602.5f)
                quadTo(476f, 559f, 416f, 559f)
                quadTo(396f, 503f, 348f, 470f)
                quadTo(300f, 437f, 240f, 440f)
                quadTo(254f, 352f, 322.5f, 296f)
                quadTo(391f, 240f, 480f, 240f)
                quadTo(580f, 240f, 650f, 310f)
                quadTo(720f, 380f, 720f, 480f)
                quadTo(720f, 558f, 675.5f, 620f)
                quadTo(631f, 682f, 558f, 707f)
                close()
                moveTo(450f, 190f)
                lineTo(450f, 40f)
                lineTo(510f, 40f)
                lineTo(510f, 190f)
                lineTo(450f, 190f)
                close()
                moveTo(706f, 296f)
                lineTo(664f, 253f)
                lineTo(770f, 147f)
                lineTo(812f, 190f)
                lineTo(706f, 296f)
                close()
                moveTo(770f, 510f)
                lineTo(770f, 450f)
                lineTo(920f, 450f)
                lineTo(920f, 510f)
                lineTo(770f, 510f)
                close()
                moveTo(771f, 812f)
                lineTo(665f, 706f)
                lineTo(708f, 663f)
                lineTo(814f, 769f)
                lineTo(771f, 812f)
                close()
                moveTo(254f, 296f)
                lineTo(148f, 190f)
                lineTo(190f, 148f)
                lineTo(296f, 254f)
                lineTo(254f, 296f)
                close()
            }
        }.build()
        return _PartlyCloudyDay!!
    }

@Suppress("ObjectPropertyName")
private var _PartlyCloudyDay: ImageVector? = null
