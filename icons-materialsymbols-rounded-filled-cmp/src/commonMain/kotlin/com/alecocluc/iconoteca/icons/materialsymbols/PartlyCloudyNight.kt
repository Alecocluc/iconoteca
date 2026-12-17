package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PartlyCloudyNight: ImageVector
    get() {
        if (_PartlyCloudyNight != null) {
            return _PartlyCloudyNight!!
        }
        _PartlyCloudyNight = ImageVector.Builder(
            name = "PartlyCloudyNight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 510f)
                quadTo(291f, 510f, 333.5f, 537.5f)
                quadTo(376f, 565f, 396f, 613f)
                lineTo(403f, 630f)
                lineTo(422f, 630f)
                quadTo(467f, 630f, 498.5f, 662f)
                quadTo(530f, 694f, 530f, 740f)
                quadTo(530f, 786f, 497.5f, 818f)
                quadTo(465f, 850f, 420f, 850f)
                lineTo(240f, 850f)
                quadTo(170f, 850f, 120f, 800f)
                quadTo(70f, 750f, 70f, 680f)
                quadTo(70f, 609f, 120f, 559.5f)
                quadTo(170f, 510f, 240f, 510f)
                close()
                moveTo(561f, 438f)
                quadTo(627f, 504f, 706.5f, 531.5f)
                quadTo(786f, 559f, 877f, 553f)
                quadTo(885f, 552f, 891f, 555.5f)
                quadTo(897f, 559f, 902f, 564f)
                quadTo(907f, 569f, 908.5f, 576f)
                quadTo(910f, 583f, 908f, 591f)
                quadTo(870f, 721f, 765.5f, 800.5f)
                quadTo(661f, 880f, 524f, 880f)
                lineTo(516f, 880f)
                quadTo(551f, 856f, 570.5f, 819f)
                quadTo(590f, 782f, 590f, 740f)
                quadTo(590f, 674f, 548f, 627f)
                quadTo(506f, 580f, 443f, 572f)
                quadTo(413f, 516f, 359f, 483f)
                quadTo(305f, 450f, 240f, 450f)
                quadTo(208f, 450f, 177.5f, 458.5f)
                quadTo(147f, 467f, 120f, 484f)
                lineTo(120f, 476f)
                quadTo(120f, 334f, 199f, 235.5f)
                quadTo(278f, 137f, 408f, 94f)
                quadTo(416f, 92f, 423.5f, 93f)
                quadTo(431f, 94f, 436f, 99f)
                quadTo(441f, 104f, 445f, 110f)
                quadTo(449f, 116f, 448f, 124f)
                quadTo(443f, 215f, 469f, 293.5f)
                quadTo(495f, 372f, 561f, 438f)
                close()
            }
        }.build()
        return _PartlyCloudyNight!!
    }

@Suppress("ObjectPropertyName")
private var _PartlyCloudyNight: ImageVector? = null
