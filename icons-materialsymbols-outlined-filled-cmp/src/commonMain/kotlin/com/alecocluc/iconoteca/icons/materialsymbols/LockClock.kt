package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LockClock: ImageVector
    get() {
        if (_LockClock != null) {
            return _LockClock!!
        }
        _LockClock = ImageVector.Builder(
            name = "LockClock",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(350f, 326f)
                lineTo(610f, 326f)
                lineTo(610f, 233f)
                quadTo(610f, 178f, 572f, 139f)
                quadTo(534f, 100f, 480f, 100f)
                quadTo(426f, 100f, 388f, 139f)
                quadTo(350f, 178f, 350f, 233f)
                lineTo(350f, 326f)
                close()
                moveTo(616f, 858f)
                quadTo(560f, 802f, 560f, 721f)
                quadTo(560f, 640f, 616f, 584f)
                quadTo(672f, 528f, 753f, 528f)
                quadTo(834f, 528f, 890f, 584f)
                quadTo(946f, 640f, 946f, 721f)
                quadTo(946f, 802f, 890f, 858f)
                quadTo(834f, 914f, 753f, 914f)
                quadTo(672f, 914f, 616f, 858f)
                close()
                moveTo(827f, 822f)
                lineTo(854f, 795f)
                lineTo(770f, 719f)
                lineTo(770f, 595f)
                lineTo(728f, 595f)
                lineTo(728f, 731f)
                lineTo(827f, 822f)
                close()
                moveTo(557f, 880f)
                lineTo(220f, 880f)
                quadTo(195f, 880f, 177.5f, 862.5f)
                quadTo(160f, 845f, 160f, 820f)
                lineTo(160f, 386f)
                quadTo(160f, 361f, 177.5f, 343.5f)
                quadTo(195f, 326f, 220f, 326f)
                lineTo(290f, 326f)
                lineTo(290f, 233f)
                quadTo(290f, 153f, 345.5f, 96.5f)
                quadTo(401f, 40f, 480f, 40f)
                quadTo(559f, 40f, 614.5f, 96.5f)
                quadTo(670f, 153f, 670f, 233f)
                lineTo(670f, 326f)
                lineTo(740f, 326f)
                quadTo(765f, 326f, 782.5f, 343.5f)
                quadTo(800f, 361f, 800f, 386f)
                lineTo(800f, 473f)
                quadTo(785f, 469f, 770f, 468f)
                quadTo(755f, 467f, 740f, 468f)
                quadTo(638f, 472f, 569f, 545.5f)
                quadTo(500f, 619f, 500f, 721f)
                quadTo(500f, 765f, 515f, 805.5f)
                quadTo(530f, 846f, 557f, 880f)
                close()
            }
        }.build()
        return _LockClock!!
    }

@Suppress("ObjectPropertyName")
private var _LockClock: ImageVector? = null
