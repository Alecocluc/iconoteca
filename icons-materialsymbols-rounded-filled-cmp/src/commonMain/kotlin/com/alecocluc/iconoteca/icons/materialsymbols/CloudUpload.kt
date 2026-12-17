package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CloudUpload: ImageVector
    get() {
        if (_CloudUpload != null) {
            return _CloudUpload!!
        }
        _CloudUpload = ImageVector.Builder(
            name = "CloudUpload",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(251f, 800f)
                quadTo(163f, 800f, 101.5f, 738.5f)
                quadTo(40f, 677f, 40f, 589f)
                quadTo(40f, 511f, 90f, 452f)
                quadTo(140f, 393f, 217f, 381f)
                quadTo(237f, 284f, 311f, 222.5f)
                quadTo(385f, 161f, 482f, 161f)
                quadTo(594f, 161f, 671f, 242.5f)
                quadTo(748f, 324f, 748f, 438f)
                lineTo(748f, 462f)
                quadTo(820f, 460f, 870f, 508.5f)
                quadTo(920f, 557f, 920f, 631f)
                quadTo(920f, 700f, 870f, 750f)
                quadTo(820f, 800f, 751f, 800f)
                lineTo(510f, 800f)
                lineTo(510f, 482f)
                lineTo(572f, 544f)
                quadTo(581f, 553f, 593f, 553f)
                quadTo(605f, 553f, 614f, 544f)
                quadTo(623f, 535f, 623f, 522.5f)
                quadTo(623f, 510f, 614f, 501f)
                lineTo(501f, 387f)
                quadTo(492f, 378f, 480f, 378f)
                quadTo(468f, 378f, 459f, 387f)
                lineTo(345f, 501f)
                quadTo(336f, 510f, 336.5f, 522f)
                quadTo(337f, 534f, 346f, 543f)
                quadTo(355f, 552f, 367.5f, 552f)
                quadTo(380f, 552f, 389f, 543f)
                lineTo(450f, 482f)
                lineTo(450f, 800f)
                lineTo(251f, 800f)
                close()
            }
        }.build()
        return _CloudUpload!!
    }

@Suppress("ObjectPropertyName")
private var _CloudUpload: ImageVector? = null
