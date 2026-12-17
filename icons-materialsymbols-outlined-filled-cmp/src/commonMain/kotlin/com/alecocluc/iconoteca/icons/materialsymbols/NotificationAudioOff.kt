package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.NotificationAudioOff: ImageVector
    get() {
        if (_NotificationAudioOff != null) {
            return _NotificationAudioOff!!
        }
        _NotificationAudioOff = ImageVector.Builder(
            name = "NotificationAudioOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(665f, 520f)
                lineTo(665f, 280f)
                lineTo(715f, 280f)
                lineTo(715f, 520f)
                lineTo(665f, 520f)
                close()
                moveTo(565f, 460f)
                lineTo(565f, 340f)
                lineTo(615f, 340f)
                lineTo(615f, 460f)
                lineTo(565f, 460f)
                close()
                moveTo(765f, 460f)
                lineTo(765f, 340f)
                lineTo(815f, 340f)
                lineTo(815f, 460f)
                lineTo(765f, 460f)
                close()
                moveTo(160f, 760f)
                lineTo(160f, 700f)
                lineTo(240f, 700f)
                lineTo(240f, 396f)
                quadTo(240f, 363f, 248.5f, 331f)
                quadTo(257f, 299f, 274f, 270f)
                lineTo(400f, 396f)
                lineTo(316f, 396f)
                lineTo(75f, 155f)
                lineTo(117f, 113f)
                lineTo(843f, 840f)
                lineTo(801f, 882f)
                lineTo(679f, 760f)
                lineTo(160f, 760f)
                close()
                moveTo(480f, 880f)
                quadTo(447f, 880f, 423.5f, 856.5f)
                quadTo(400f, 833f, 400f, 800f)
                lineTo(560f, 800f)
                quadTo(560f, 833f, 536.5f, 856.5f)
                quadTo(513f, 880f, 480f, 880f)
                close()
                moveTo(511f, 423f)
                lineTo(310f, 222f)
                quadTo(333f, 199f, 360.5f, 184f)
                quadTo(388f, 169f, 420f, 162f)
                lineTo(420f, 140f)
                quadTo(420f, 115f, 437.5f, 97.5f)
                quadTo(455f, 80f, 480f, 80f)
                quadTo(505f, 80f, 522.5f, 97.5f)
                quadTo(540f, 115f, 540f, 140f)
                lineTo(540f, 162f)
                quadTo(573f, 169f, 601f, 185f)
                quadTo(629f, 201f, 652f, 224f)
                quadTo(583f, 239f, 542.5f, 296.5f)
                quadTo(502f, 354f, 511f, 423f)
                close()
            }
        }.build()
        return _NotificationAudioOff!!
    }

@Suppress("ObjectPropertyName")
private var _NotificationAudioOff: ImageVector? = null
