package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Sticker: ImageVector
    get() {
        if (_Sticker != null) {
            return _Sticker!!
        }
        _Sticker = ImageVector.Builder(
            name = "Sticker",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(458f, 600f)
                quadTo(522f, 600f, 572.5f, 563.5f)
                quadTo(623f, 527f, 640f, 467f)
                quadTo(642f, 461f, 637.5f, 456.5f)
                quadTo(633f, 452f, 627f, 454f)
                lineTo(341f, 536f)
                quadTo(334f, 538f, 332.5f, 545f)
                quadTo(331f, 552f, 336f, 557f)
                quadTo(362f, 579f, 393f, 589.5f)
                quadTo(424f, 600f, 458f, 600f)
                close()
                moveTo(279f, 444f)
                lineTo(390f, 410f)
                quadTo(392f, 383f, 373f, 363.5f)
                quadTo(354f, 344f, 327f, 344f)
                quadTo(302f, 344f, 284.5f, 361.5f)
                quadTo(267f, 379f, 267f, 404f)
                quadTo(267f, 415f, 270f, 425f)
                quadTo(273f, 435f, 279f, 444f)
                close()
                moveTo(538f, 366f)
                lineTo(648f, 336f)
                quadTo(651f, 310f, 632f, 290.5f)
                quadTo(613f, 271f, 586f, 271f)
                quadTo(561f, 271f, 543.5f, 288.5f)
                quadTo(526f, 306f, 526f, 331f)
                quadTo(526f, 341f, 529f, 349.5f)
                quadTo(532f, 358f, 538f, 366f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 614f)
                quadTo(840f, 626f, 835f, 637.5f)
                quadTo(830f, 649f, 822f, 657f)
                lineTo(657f, 822f)
                quadTo(649f, 830f, 637.5f, 835f)
                quadTo(626f, 840f, 614f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(609f, 780f)
                lineTo(780f, 609f)
                lineTo(697f, 609f)
                quadTo(662f, 609f, 635.5f, 635.5f)
                quadTo(609f, 662f, 609f, 697f)
                lineTo(609f, 780f)
                close()
            }
        }.build()
        return _Sticker!!
    }

@Suppress("ObjectPropertyName")
private var _Sticker: ImageVector? = null
