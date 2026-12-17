package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.WifiOff: ImageVector
    get() {
        if (_WifiOff != null) {
            return _WifiOff!!
        }
        _WifiOff = ImageVector.Builder(
            name = "WifiOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(805f, 891f)
                lineTo(411f, 497f)
                quadTo(357f, 510f, 311.5f, 539f)
                quadTo(266f, 568f, 232f, 603f)
                lineTo(169f, 540f)
                quadTo(206f, 503f, 245.5f, 475f)
                quadTo(285f, 447f, 340f, 425f)
                lineTo(229f, 314f)
                quadTo(182f, 337f, 140f, 368.5f)
                quadTo(98f, 400f, 63f, 434f)
                lineTo(0f, 371f)
                quadTo(36f, 334f, 77f, 302f)
                quadTo(118f, 270f, 161f, 247f)
                lineTo(69f, 155f)
                lineTo(112f, 112f)
                lineTo(848f, 848f)
                lineTo(805f, 891f)
                close()
                moveTo(417f, 806f)
                quadTo(390f, 779f, 390f, 743f)
                quadTo(390f, 707f, 417f, 680f)
                quadTo(444f, 653f, 480f, 653f)
                quadTo(516f, 653f, 543f, 680f)
                quadTo(570f, 707f, 570f, 743f)
                quadTo(570f, 779f, 543f, 806f)
                quadTo(516f, 833f, 480f, 833f)
                quadTo(444f, 833f, 417f, 806f)
                close()
                moveTo(728f, 603f)
                quadTo(695f, 571f, 668f, 551.5f)
                quadTo(641f, 532f, 599f, 513f)
                lineTo(486f, 400f)
                quadTo(581f, 402f, 653.5f, 439f)
                quadTo(726f, 476f, 791f, 540f)
                lineTo(728f, 603f)
                close()
                moveTo(897f, 434f)
                quadTo(809f, 350f, 704.5f, 300f)
                quadTo(600f, 250f, 480f, 250f)
                quadTo(443f, 250f, 409f, 254.5f)
                quadTo(375f, 259f, 352f, 267f)
                lineTo(279f, 194f)
                quadTo(323f, 178f, 374.5f, 169f)
                quadTo(426f, 160f, 480f, 160f)
                quadTo(620f, 160f, 743.5f, 218f)
                quadTo(867f, 276f, 960f, 371f)
                lineTo(897f, 434f)
                close()
            }
        }.build()
        return _WifiOff!!
    }

@Suppress("ObjectPropertyName")
private var _WifiOff: ImageVector? = null
