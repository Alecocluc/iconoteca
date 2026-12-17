package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.NotificationsPaused: ImageVector
    get() {
        if (_NotificationsPaused != null) {
            return _NotificationsPaused!!
        }
        _NotificationsPaused = ImageVector.Builder(
            name = "NotificationsPaused",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(190f, 760f)
                quadTo(177f, 760f, 168.5f, 751.5f)
                quadTo(160f, 743f, 160f, 730f)
                quadTo(160f, 717f, 168.5f, 708.5f)
                quadTo(177f, 700f, 190f, 700f)
                lineTo(240f, 700f)
                lineTo(240f, 396f)
                quadTo(240f, 312f, 289.5f, 245.5f)
                quadTo(339f, 179f, 420f, 162f)
                lineTo(420f, 140f)
                quadTo(420f, 115f, 437.5f, 97.5f)
                quadTo(455f, 80f, 480f, 80f)
                quadTo(505f, 80f, 522.5f, 97.5f)
                quadTo(540f, 115f, 540f, 140f)
                lineTo(540f, 162f)
                quadTo(621f, 179f, 670.5f, 245.5f)
                quadTo(720f, 312f, 720f, 396f)
                lineTo(720f, 700f)
                lineTo(770f, 700f)
                quadTo(783f, 700f, 791.5f, 708.5f)
                quadTo(800f, 717f, 800f, 730f)
                quadTo(800f, 743f, 791.5f, 751.5f)
                quadTo(783f, 760f, 770f, 760f)
                lineTo(190f, 760f)
                close()
                moveTo(480f, 880f)
                quadTo(447f, 880f, 423.5f, 856.5f)
                quadTo(400f, 833f, 400f, 800f)
                lineTo(560f, 800f)
                quadTo(560f, 833f, 536.5f, 856.5f)
                quadTo(513f, 880f, 480f, 880f)
                close()
                moveTo(555f, 620f)
                quadTo(566f, 620f, 574.5f, 612f)
                quadTo(583f, 604f, 583f, 592f)
                quadTo(583f, 581f, 574.5f, 572.5f)
                quadTo(566f, 564f, 555f, 564f)
                lineTo(459f, 564f)
                lineTo(577f, 413f)
                quadTo(580f, 409f, 581.5f, 404.5f)
                quadTo(583f, 400f, 583f, 395f)
                lineTo(583f, 377f)
                quadTo(583f, 366f, 574.5f, 357.5f)
                quadTo(566f, 349f, 555f, 349f)
                lineTo(406f, 349f)
                quadTo(395f, 349f, 386.5f, 357f)
                quadTo(378f, 365f, 378f, 377f)
                quadTo(378f, 388f, 386.5f, 396.5f)
                quadTo(395f, 405f, 406f, 405f)
                lineTo(501f, 405f)
                lineTo(384f, 556f)
                quadTo(381f, 560f, 379.5f, 564.5f)
                quadTo(378f, 569f, 378f, 574f)
                lineTo(378f, 592f)
                quadTo(378f, 603f, 386.5f, 611.5f)
                quadTo(395f, 620f, 406f, 620f)
                lineTo(555f, 620f)
                close()
            }
        }.build()
        return _NotificationsPaused!!
    }

@Suppress("ObjectPropertyName")
private var _NotificationsPaused: ImageVector? = null
