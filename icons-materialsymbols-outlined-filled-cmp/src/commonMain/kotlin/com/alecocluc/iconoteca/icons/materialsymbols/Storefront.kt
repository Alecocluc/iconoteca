package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Storefront: ImageVector
    get() {
        if (_Storefront != null) {
            return _Storefront!!
        }
        _Storefront = ImageVector.Builder(
            name = "Storefront",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(840f, 441f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(179f, 840f)
                quadTo(155f, 840f, 137f, 822f)
                quadTo(119f, 804f, 119f, 780f)
                lineTo(119f, 441f)
                quadTo(91f, 417f, 82f, 382f)
                quadTo(73f, 347f, 84f, 312f)
                lineTo(127f, 177f)
                quadTo(135f, 150f, 155f, 135f)
                quadTo(175f, 120f, 201f, 120f)
                lineTo(754f, 120f)
                quadTo(782f, 120f, 803f, 135.5f)
                quadTo(824f, 151f, 832f, 177f)
                lineTo(876f, 312f)
                quadTo(887f, 347f, 877.5f, 382f)
                quadTo(868f, 417f, 840f, 441f)
                close()
                moveTo(570f, 410f)
                quadTo(599f, 410f, 619f, 391f)
                quadTo(639f, 372f, 635f, 345f)
                lineTo(610f, 180f)
                lineTo(510f, 180f)
                lineTo(510f, 345f)
                quadTo(510f, 371f, 527f, 390.5f)
                quadTo(544f, 410f, 570f, 410f)
                close()
                moveTo(383f, 410f)
                quadTo(411f, 410f, 430.5f, 391f)
                quadTo(450f, 372f, 450f, 345f)
                lineTo(450f, 180f)
                lineTo(350f, 180f)
                lineTo(325f, 345f)
                quadTo(321f, 371f, 339f, 390.5f)
                quadTo(357f, 410f, 383f, 410f)
                close()
                moveTo(201f, 410f)
                quadTo(225f, 410f, 242.5f, 393.5f)
                quadTo(260f, 377f, 263f, 353f)
                lineTo(289f, 180f)
                lineTo(189f, 180f)
                lineTo(143f, 326f)
                quadTo(133f, 357f, 151f, 383.5f)
                quadTo(169f, 410f, 201f, 410f)
                close()
                moveTo(758f, 410f)
                quadTo(790f, 410f, 808.5f, 384f)
                quadTo(827f, 358f, 817f, 326f)
                lineTo(771f, 180f)
                lineTo(671f, 180f)
                lineTo(697f, 353f)
                quadTo(700f, 377f, 717.5f, 393.5f)
                quadTo(735f, 410f, 758f, 410f)
                close()
            }
        }.build()
        return _Storefront!!
    }

@Suppress("ObjectPropertyName")
private var _Storefront: ImageVector? = null
