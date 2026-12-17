package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CurrencyLira: ImageVector
    get() {
        if (_CurrencyLira != null) {
            return _CurrencyLira!!
        }
        _CurrencyLira = ImageVector.Builder(
            name = "CurrencyLira",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(370f, 810f)
                lineTo(370f, 616f)
                lineTo(286f, 668f)
                quadTo(271f, 677f, 255.5f, 669f)
                quadTo(240f, 661f, 240f, 643f)
                quadTo(240f, 635f, 243.5f, 628.5f)
                quadTo(247f, 622f, 254f, 617f)
                lineTo(370f, 545f)
                lineTo(370f, 427f)
                lineTo(285f, 480f)
                quadTo(270f, 489f, 255f, 480.5f)
                quadTo(240f, 472f, 240f, 454f)
                quadTo(240f, 446f, 243.5f, 439.5f)
                quadTo(247f, 433f, 254f, 429f)
                lineTo(370f, 356f)
                lineTo(370f, 150f)
                quadTo(370f, 137f, 378.5f, 128.5f)
                quadTo(387f, 120f, 400f, 120f)
                quadTo(413f, 120f, 421.5f, 128.5f)
                quadTo(430f, 137f, 430f, 150f)
                lineTo(430f, 318f)
                lineTo(555f, 240f)
                quadTo(570f, 231f, 585f, 239.5f)
                quadTo(600f, 248f, 600f, 266f)
                quadTo(600f, 274f, 596.5f, 280.5f)
                quadTo(593f, 287f, 586f, 291f)
                lineTo(430f, 389f)
                lineTo(430f, 507f)
                lineTo(555f, 429f)
                quadTo(570f, 420f, 585f, 428.5f)
                quadTo(600f, 437f, 600f, 455f)
                quadTo(600f, 463f, 596.5f, 469.5f)
                quadTo(593f, 476f, 586f, 480f)
                lineTo(430f, 578f)
                lineTo(430f, 780f)
                lineTo(449f, 780f)
                quadTo(531f, 780f, 589f, 730.5f)
                quadTo(647f, 681f, 658f, 606f)
                quadTo(660f, 594f, 669f, 587f)
                quadTo(678f, 580f, 690f, 580f)
                quadTo(702f, 580f, 711f, 587.5f)
                quadTo(720f, 595f, 718f, 606f)
                quadTo(706f, 707f, 630.5f, 773.5f)
                quadTo(555f, 840f, 450f, 840f)
                lineTo(400f, 840f)
                quadTo(387f, 840f, 378.5f, 831.5f)
                quadTo(370f, 823f, 370f, 810f)
                close()
            }
        }.build()
        return _CurrencyLira!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyLira: ImageVector? = null
