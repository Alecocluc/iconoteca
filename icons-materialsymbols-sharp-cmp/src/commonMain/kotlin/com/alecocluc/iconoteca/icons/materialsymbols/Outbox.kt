package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Outbox: ImageVector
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
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 644f)
                lineTo(634f, 644f)
                quadTo(608f, 684f, 566.5f, 705.5f)
                quadTo(525f, 727f, 480f, 727f)
                quadTo(435f, 727f, 393.5f, 705.5f)
                quadTo(352f, 684f, 326f, 644f)
                lineTo(180f, 644f)
                lineTo(180f, 780f)
                close()
                moveTo(554f, 643.5f)
                quadTo(587f, 620f, 610f, 584f)
                lineTo(780f, 584f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 584f)
                lineTo(350f, 584f)
                quadTo(373f, 620f, 406f, 643.5f)
                quadTo(439f, 667f, 480f, 667f)
                quadTo(521f, 667f, 554f, 643.5f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(180f, 780f)
                close()
                moveTo(453f, 538f)
                lineTo(453f, 349f)
                lineTo(374f, 428f)
                lineTo(331f, 385f)
                lineTo(483f, 233f)
                lineTo(635f, 385f)
                lineTo(592f, 428f)
                lineTo(513f, 349f)
                lineTo(513f, 538f)
                lineTo(453f, 538f)
                close()
            }
        }.build()
        return _Outbox!!
    }

@Suppress("ObjectPropertyName")
private var _Outbox: ImageVector? = null
