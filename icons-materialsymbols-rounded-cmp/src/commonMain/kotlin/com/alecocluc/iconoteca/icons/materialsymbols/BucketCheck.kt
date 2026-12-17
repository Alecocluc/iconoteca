package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.BucketCheck: ImageVector
    get() {
        if (_BucketCheck != null) {
            return _BucketCheck!!
        }
        _BucketCheck = ImageVector.Builder(
            name = "BucketCheck",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 840f)
                quadTo(233.65f, 840f, 214.32f, 823.5f)
                quadTo(195f, 807f, 191f, 781f)
                lineTo(125f, 319f)
                quadTo(123f, 305f, 131.98f, 295f)
                quadTo(140.95f, 285f, 155f, 285f)
                lineTo(243f, 285f)
                lineTo(243f, 180f)
                quadTo(243f, 155.25f, 260.63f, 137.62f)
                quadTo(278.25f, 120f, 303f, 120f)
                lineTo(658f, 120f)
                quadTo(682.75f, 120f, 700.38f, 137.62f)
                quadTo(718f, 155.25f, 718f, 180f)
                lineTo(718f, 285f)
                lineTo(806f, 285f)
                quadTo(819.71f, 285f, 828.86f, 295f)
                quadTo(838f, 305f, 836f, 319f)
                lineTo(770f, 781f)
                quadTo(766f, 807f, 746.5f, 823.5f)
                quadTo(727f, 840f, 701f, 840f)
                lineTo(260f, 840f)
                close()
                moveTo(189f, 345f)
                lineTo(252f, 780f)
                lineTo(710.12f, 780f)
                lineTo(772f, 345f)
                lineTo(189f, 345f)
                close()
                moveTo(437f, 585f)
                lineTo(399f, 548f)
                quadTo(390f, 540f, 378f, 539.5f)
                quadTo(366f, 539f, 357f, 548f)
                quadTo(348f, 557f, 348f, 569f)
                quadTo(348f, 581f, 357f, 590f)
                lineTo(416f, 649f)
                quadTo(424.8f, 658f, 436.9f, 658f)
                quadTo(449f, 658f, 458f, 649f)
                lineTo(604f, 503f)
                quadTo(613f, 494f, 613.5f, 481.5f)
                quadTo(614f, 469f, 604.79f, 460f)
                quadTo(595.57f, 451f, 583.29f, 451f)
                quadTo(571f, 451f, 562f, 460f)
                lineTo(437f, 585f)
                close()
                moveTo(303f, 285f)
                lineTo(658f, 285f)
                lineTo(658f, 180f)
                lineTo(303f, 180f)
                lineTo(303f, 285f)
                close()
                moveTo(481f, 562f)
                close()
            }
        }.build()
        return _BucketCheck!!
    }

@Suppress("ObjectPropertyName")
private var _BucketCheck: ImageVector? = null
