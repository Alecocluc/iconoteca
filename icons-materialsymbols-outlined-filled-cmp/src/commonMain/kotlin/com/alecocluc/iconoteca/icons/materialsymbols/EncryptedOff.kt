package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.EncryptedOff: ImageVector
    get() {
        if (_EncryptedOff != null) {
            return _EncryptedOff!!
        }
        _EncryptedOff = ImageVector.Builder(
            name = "EncryptedOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(440f, 534f)
                lineTo(429f, 600f)
                lineTo(506f, 600f)
                lineTo(440f, 534f)
                close()
                moveTo(810f, 903f)
                lineTo(670f, 765f)
                quadTo(626f, 809f, 580f, 837f)
                quadTo(534f, 865f, 480f, 879f)
                quadTo(337f, 840f, 248.5f, 714.5f)
                quadTo(160f, 589f, 160f, 436f)
                lineTo(160f, 253f)
                lineTo(55f, 148f)
                lineTo(98f, 105f)
                lineTo(853f, 860f)
                lineTo(810f, 903f)
                close()
                moveTo(743f, 665f)
                lineTo(523f, 445f)
                quadTo(535f, 435f, 542.5f, 421f)
                quadTo(550f, 407f, 550f, 390f)
                quadTo(550f, 361f, 529.5f, 340.5f)
                quadTo(509f, 320f, 480f, 320f)
                quadTo(463f, 320f, 449f, 327.5f)
                quadTo(435f, 335f, 425f, 347f)
                lineTo(246f, 167f)
                lineTo(480f, 79f)
                lineTo(800f, 198f)
                lineTo(800f, 436f)
                quadTo(800f, 495f, 785f, 553.5f)
                quadTo(770f, 612f, 743f, 665f)
                close()
            }
        }.build()
        return _EncryptedOff!!
    }

@Suppress("ObjectPropertyName")
private var _EncryptedOff: ImageVector? = null
