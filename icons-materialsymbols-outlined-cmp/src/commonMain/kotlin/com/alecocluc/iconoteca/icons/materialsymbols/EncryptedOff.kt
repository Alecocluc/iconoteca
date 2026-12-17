package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.EncryptedOff: ImageVector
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
                moveTo(524f, 445f)
                quadTo(536f, 435f, 543f, 421f)
                quadTo(550f, 407f, 550f, 390f)
                quadTo(550f, 361f, 529.5f, 340.5f)
                quadTo(509f, 320f, 480f, 320f)
                quadTo(463f, 320f, 449f, 327f)
                quadTo(435f, 334f, 425f, 346f)
                lineTo(524f, 445f)
                close()
                moveTo(743f, 665f)
                lineTo(698f, 619f)
                quadTo(718f, 584f, 729f, 529.5f)
                quadTo(740f, 475f, 740f, 436f)
                lineTo(740f, 240f)
                lineTo(480f, 144f)
                lineTo(292f, 213f)
                lineTo(246f, 167f)
                lineTo(480f, 79f)
                lineTo(800f, 198f)
                lineTo(800f, 436f)
                quadTo(800f, 495f, 785f, 553.5f)
                quadTo(770f, 612f, 743f, 665f)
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
                moveTo(440f, 534f)
                close()
                moveTo(461f, 381f)
                close()
                moveTo(480f, 817f)
                quadTo(522f, 803f, 560.5f, 777.5f)
                quadTo(599f, 752f, 628f, 722f)
                lineTo(506f, 600f)
                lineTo(429f, 600f)
                lineTo(440f, 534f)
                lineTo(220f, 313f)
                lineTo(220f, 436f)
                quadTo(220f, 566f, 293f, 672.5f)
                quadTo(366f, 779f, 480f, 817f)
                close()
            }
        }.build()
        return _EncryptedOff!!
    }

@Suppress("ObjectPropertyName")
private var _EncryptedOff: ImageVector? = null
