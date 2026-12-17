package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.HangoutVideoOff: ImageVector
    get() {
        if (_HangoutVideoOff != null) {
            return _HangoutVideoOff!!
        }
        _HangoutVideoOff = ImageVector.Builder(
            name = "HangoutVideoOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(400f, 321f)
                lineTo(538f, 321f)
                quadTo(550.75f, 321f, 559.38f, 329.62f)
                quadTo(568f, 338.25f, 568f, 351f)
                lineTo(568f, 489f)
                lineTo(400f, 321f)
                close()
                moveTo(545f, 466f)
                lineTo(688f, 353f)
                quadTo(699f, 344f, 711.5f, 350.5f)
                quadTo(724f, 357f, 724f, 371f)
                lineTo(724f, 645f)
                lineTo(545f, 466f)
                close()
                moveTo(865f, 783f)
                quadTo(874f, 775f, 881f, 763f)
                quadTo(888f, 751f, 888f, 731f)
                lineTo(888f, 224f)
                quadTo(888f, 200f, 870f, 182f)
                quadTo(852f, 164f, 828f, 164f)
                lineTo(243f, 164f)
                lineTo(303f, 224f)
                lineTo(828f, 224f)
                lineTo(828f, 746f)
                lineTo(865f, 783f)
                close()
                moveTo(161f, 164f)
                lineTo(221f, 224f)
                lineTo(152f, 224f)
                lineTo(152f, 731f)
                lineTo(643f, 731f)
                lineTo(543f, 631f)
                lineTo(287f, 631f)
                quadTo(274.25f, 631f, 265.63f, 622.37f)
                quadTo(257f, 613.75f, 257f, 601f)
                lineTo(257f, 345f)
                lineTo(60f, 148f)
                quadTo(51f, 139f, 50.5f, 126.53f)
                quadTo(50f, 114.07f, 59f, 105f)
                quadTo(68f, 96f, 80.5f, 96f)
                quadTo(93f, 96f, 102f, 105f)
                lineTo(865f, 868f)
                quadTo(874f, 877f, 874f, 889f)
                quadTo(874f, 901f, 865f, 910f)
                quadTo(856f, 919f, 843.5f, 919f)
                quadTo(831f, 919f, 822f, 910f)
                lineTo(702f, 791f)
                lineTo(152f, 791f)
                quadTo(128f, 791f, 110f, 773f)
                quadTo(92f, 755f, 92f, 731f)
                lineTo(92f, 224f)
                quadTo(92f, 200f, 110f, 182f)
                quadTo(128f, 164f, 152f, 164f)
                lineTo(161f, 164f)
                close()
                moveTo(567f, 488f)
                close()
                moveTo(399f, 487f)
                close()
            }
        }.build()
        return _HangoutVideoOff!!
    }

@Suppress("ObjectPropertyName")
private var _HangoutVideoOff: ImageVector? = null
