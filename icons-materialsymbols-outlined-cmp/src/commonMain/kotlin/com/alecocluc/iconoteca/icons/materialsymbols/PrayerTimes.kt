package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.PrayerTimes: ImageVector
    get() {
        if (_PrayerTimes != null) {
            return _PrayerTimes!!
        }
        _PrayerTimes = ImageVector.Builder(
            name = "PrayerTimes",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(521f, 460f)
                lineTo(580f, 417f)
                lineTo(638f, 460f)
                lineTo(615f, 392f)
                lineTo(674f, 349f)
                lineTo(602f, 349f)
                lineTo(580f, 280f)
                lineTo(558f, 349f)
                lineTo(485f, 349f)
                lineTo(544f, 392f)
                lineTo(521f, 460f)
                close()
                moveTo(480f, 680f)
                quadTo(563f, 680f, 621.5f, 622f)
                quadTo(680f, 564f, 680f, 480f)
                quadTo(680f, 472f, 679.5f, 464f)
                quadTo(679f, 456f, 677f, 448f)
                quadTo(666f, 495f, 628f, 525.5f)
                quadTo(590f, 556f, 539f, 556f)
                quadTo(479f, 556f, 438f, 515f)
                quadTo(397f, 474f, 397f, 414f)
                quadTo(397f, 368f, 423f, 331.5f)
                quadTo(449f, 295f, 491f, 280f)
                lineTo(480f, 280f)
                quadTo(396f, 280f, 338f, 338.5f)
                quadTo(280f, 397f, 280f, 480f)
                quadTo(280f, 564f, 338f, 622f)
                quadTo(396f, 680f, 480f, 680f)
                close()
                moveTo(481f, 931f)
                lineTo(346f, 800f)
                lineTo(160f, 800f)
                lineTo(160f, 614f)
                lineTo(26f, 480f)
                lineTo(160f, 346f)
                lineTo(160f, 160f)
                lineTo(346f, 160f)
                lineTo(481f, 26f)
                lineTo(614f, 160f)
                lineTo(800f, 160f)
                lineTo(800f, 346f)
                lineTo(934f, 480f)
                lineTo(800f, 614f)
                lineTo(800f, 800f)
                lineTo(614f, 800f)
                lineTo(481f, 931f)
                close()
                moveTo(481f, 847f)
                lineTo(589f, 740f)
                lineTo(740f, 740f)
                lineTo(740f, 589f)
                lineTo(849f, 480f)
                lineTo(740f, 371f)
                lineTo(740f, 220f)
                lineTo(589f, 220f)
                lineTo(481f, 111f)
                lineTo(371f, 220f)
                lineTo(220f, 220f)
                lineTo(220f, 371f)
                lineTo(111f, 480f)
                lineTo(220f, 589f)
                lineTo(220f, 740f)
                lineTo(370f, 740f)
                lineTo(481f, 847f)
                close()
                moveTo(480f, 479f)
                close()
            }
        }.build()
        return _PrayerTimes!!
    }

@Suppress("ObjectPropertyName")
private var _PrayerTimes: ImageVector? = null
