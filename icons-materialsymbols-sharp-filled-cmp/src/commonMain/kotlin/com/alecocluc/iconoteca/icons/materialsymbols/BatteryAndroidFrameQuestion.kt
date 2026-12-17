package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.BatteryAndroidFrameQuestion: ImageVector
    get() {
        if (_BatteryAndroidFrameQuestion != null) {
            return _BatteryAndroidFrameQuestion!!
        }
        _BatteryAndroidFrameQuestion = ImageVector.Builder(
            name = "BatteryAndroidFrameQuestion",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 720f)
                lineTo(40f, 240f)
                lineTo(729f, 240f)
                quadTo(706f, 250f, 687.5f, 265f)
                quadTo(669f, 280f, 655f, 300f)
                lineTo(100f, 300f)
                lineTo(100f, 660f)
                lineTo(714f, 660f)
                quadTo(716f, 679f, 726f, 694f)
                quadTo(736f, 709f, 751f, 720f)
                lineTo(40f, 720f)
                close()
                moveTo(773f, 664f)
                quadTo(762f, 653f, 762f, 638f)
                quadTo(762f, 623f, 773f, 612f)
                quadTo(784f, 601f, 799f, 601f)
                quadTo(814f, 601f, 825f, 612f)
                quadTo(836f, 623f, 836f, 638f)
                quadTo(836f, 653f, 825f, 664f)
                quadTo(814f, 675f, 799f, 675f)
                quadTo(784f, 675f, 773f, 664f)
                close()
                moveTo(774f, 551f)
                quadTo(774f, 533f, 776.5f, 518.5f)
                quadTo(779f, 504f, 784f, 492f)
                quadTo(789f, 481f, 797f, 470.5f)
                quadTo(805f, 460f, 822f, 445f)
                quadTo(841f, 428f, 849.5f, 413.5f)
                quadTo(858f, 399f, 858f, 384f)
                quadTo(858f, 363f, 841.5f, 348f)
                quadTo(825f, 333f, 802f, 333f)
                quadTo(779f, 333f, 761.5f, 345.5f)
                quadTo(744f, 358f, 736f, 379f)
                lineTo(691f, 361f)
                quadTo(702f, 327f, 733f, 306f)
                quadTo(764f, 285f, 802f, 285f)
                quadTo(847f, 285f, 877.5f, 313f)
                quadTo(908f, 341f, 908f, 382f)
                quadTo(908f, 405f, 896f, 428f)
                quadTo(884f, 451f, 860f, 473f)
                quadTo(849f, 484f, 842f, 492f)
                quadTo(835f, 500f, 831f, 508f)
                quadTo(828f, 514f, 824f, 551f)
                lineTo(774f, 551f)
                close()
                moveTo(130f, 630f)
                lineTo(130f, 330f)
                lineTo(655f, 330f)
                lineTo(655f, 630f)
                lineTo(130f, 630f)
                close()
            }
        }.build()
        return _BatteryAndroidFrameQuestion!!
    }

@Suppress("ObjectPropertyName")
private var _BatteryAndroidFrameQuestion: ImageVector? = null
