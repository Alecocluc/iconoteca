package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Outbox: ImageVector
    get() {
        if (_Outbox != null) {
            return _Outbox!!
        }
        _Outbox = ImageVector.Builder(
            name = "Outbox",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(480f, 667f)
                quadTo(515f, 667f, 544f, 649f)
                quadTo(573f, 631f, 591f, 601f)
                quadTo(597f, 590f, 609f, 587f)
                quadTo(621f, 584f, 633f, 584f)
                lineTo(780f, 584f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 584f)
                lineTo(327f, 584f)
                quadTo(339f, 584f, 351f, 587f)
                quadTo(363f, 590f, 369f, 601f)
                quadTo(387f, 631f, 416f, 649f)
                quadTo(445f, 667f, 480f, 667f)
                close()
                moveTo(453f, 349f)
                lineTo(395f, 407f)
                quadTo(386f, 416f, 374f, 416f)
                quadTo(362f, 416f, 353f, 407f)
                quadTo(344f, 398f, 344f, 385.5f)
                quadTo(344f, 373f, 353f, 364f)
                lineTo(462f, 254f)
                quadTo(467f, 249f, 472f, 247f)
                quadTo(477f, 245f, 483f, 245f)
                quadTo(489f, 245f, 494f, 247f)
                quadTo(499f, 249f, 504f, 254f)
                lineTo(614f, 364f)
                quadTo(623f, 373f, 623f, 385f)
                quadTo(623f, 397f, 614f, 406f)
                quadTo(605f, 415f, 592.5f, 415f)
                quadTo(580f, 415f, 571f, 406f)
                lineTo(513f, 349f)
                lineTo(513f, 508f)
                quadTo(513f, 521f, 504.5f, 529.5f)
                quadTo(496f, 538f, 483f, 538f)
                quadTo(470f, 538f, 461.5f, 529.5f)
                quadTo(453f, 521f, 453f, 508f)
                lineTo(453f, 349f)
                close()
            }
        }.build()
        return _Outbox!!
    }

@Suppress("ObjectPropertyName")
private var _Outbox: ImageVector? = null
