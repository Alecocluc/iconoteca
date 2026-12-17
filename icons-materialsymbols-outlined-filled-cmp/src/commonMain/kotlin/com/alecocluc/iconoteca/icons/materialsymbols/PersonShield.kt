package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PersonShield: ImageVector
    get() {
        if (_PersonShield != null) {
            return _PersonShield!!
        }
        _PersonShield = ImageVector.Builder(
            name = "PersonShield",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(726f, 880f)
                quadTo(655f, 862f, 613.5f, 802f)
                quadTo(572f, 742f, 572f, 668f)
                lineTo(572f, 570f)
                lineTo(726f, 493f)
                lineTo(880f, 570f)
                lineTo(880f, 668f)
                quadTo(880f, 742f, 838.5f, 802f)
                quadTo(797f, 862f, 726f, 880f)
                close()
                moveTo(160f, 800f)
                lineTo(160f, 706f)
                quadTo(160f, 668f, 179f, 641f)
                quadTo(198f, 614f, 228f, 600f)
                quadTo(295f, 570f, 356.5f, 555f)
                quadTo(418f, 540f, 480f, 540f)
                lineTo(496f, 540f)
                quadTo(504f, 540f, 512f, 541f)
                lineTo(512f, 668f)
                quadTo(512f, 703f, 520f, 736f)
                quadTo(528f, 769f, 543f, 800f)
                lineTo(160f, 800f)
                close()
                moveTo(373.5f, 435.5f)
                quadTo(330f, 392f, 330f, 329f)
                quadTo(330f, 266f, 373.5f, 222.5f)
                quadTo(417f, 179f, 480f, 179f)
                quadTo(543f, 179f, 586.5f, 222.5f)
                quadTo(630f, 266f, 630f, 329f)
                quadTo(630f, 392f, 586.5f, 435.5f)
                quadTo(543f, 479f, 480f, 479f)
                quadTo(417f, 479f, 373.5f, 435.5f)
                close()
            }
        }.build()
        return _PersonShield!!
    }

@Suppress("ObjectPropertyName")
private var _PersonShield: ImageVector? = null
