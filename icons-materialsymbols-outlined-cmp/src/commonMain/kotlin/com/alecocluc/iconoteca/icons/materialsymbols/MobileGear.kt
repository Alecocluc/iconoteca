package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MobileGear: ImageVector
    get() {
        if (_MobileGear != null) {
            return _MobileGear!!
        }
        _MobileGear = ImageVector.Builder(
            name = "MobileGear",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 920f)
                quadTo(235f, 920f, 217.5f, 902.5f)
                quadTo(200f, 885f, 200f, 860f)
                lineTo(200f, 100f)
                quadTo(200f, 76f, 218f, 58f)
                quadTo(236f, 40f, 260f, 40f)
                lineTo(698f, 40f)
                quadTo(723f, 40f, 740.5f, 57.5f)
                quadTo(758f, 75f, 758f, 100f)
                lineTo(758f, 250f)
                quadTo(776f, 253f, 788f, 267f)
                quadTo(800f, 281f, 800f, 299f)
                lineTo(800f, 373f)
                quadTo(800f, 392f, 788f, 406f)
                quadTo(776f, 420f, 758f, 423f)
                lineTo(758f, 860f)
                quadTo(758f, 885f, 740.5f, 902.5f)
                quadTo(723f, 920f, 698f, 920f)
                lineTo(260f, 920f)
                close()
                moveTo(260f, 860f)
                lineTo(698f, 860f)
                lineTo(698f, 100f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
                moveTo(260f, 860f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
                moveTo(451f, 628f)
                lineTo(507f, 628f)
                lineTo(512f, 582f)
                quadTo(524f, 579f, 534f, 573f)
                quadTo(544f, 567f, 551f, 559f)
                lineTo(591f, 578f)
                lineTo(620f, 532f)
                lineTo(584f, 505f)
                quadTo(589f, 494f, 589f, 478f)
                quadTo(589f, 462f, 584f, 451f)
                lineTo(620f, 424f)
                lineTo(591f, 378f)
                lineTo(551f, 397f)
                quadTo(544f, 389f, 535f, 383f)
                quadTo(526f, 377f, 512f, 374f)
                lineTo(507f, 328f)
                lineTo(451f, 328f)
                lineTo(446f, 374f)
                quadTo(432f, 377f, 423f, 383f)
                quadTo(414f, 389f, 407f, 397f)
                lineTo(367f, 378f)
                lineTo(338f, 424f)
                lineTo(374f, 451f)
                quadTo(369f, 462f, 369f, 478f)
                quadTo(369f, 494f, 374f, 505f)
                lineTo(338f, 532f)
                lineTo(367f, 578f)
                lineTo(407f, 559f)
                quadTo(414f, 567f, 424f, 573f)
                quadTo(434f, 579f, 446f, 582f)
                lineTo(451f, 628f)
                close()
                moveTo(432f, 525f)
                quadTo(413f, 506f, 413f, 478f)
                quadTo(413f, 450f, 432f, 431f)
                quadTo(451f, 412f, 479f, 412f)
                quadTo(507f, 412f, 526f, 431f)
                quadTo(545f, 450f, 545f, 478f)
                quadTo(545f, 506f, 526f, 525f)
                quadTo(507f, 544f, 479f, 544f)
                quadTo(451f, 544f, 432f, 525f)
                close()
            }
        }.build()
        return _MobileGear!!
    }

@Suppress("ObjectPropertyName")
private var _MobileGear: ImageVector? = null
