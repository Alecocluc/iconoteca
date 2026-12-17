package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.CloudUpload: ImageVector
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
                moveTo(250f, 800f)
                quadTo(164f, 800f, 102f, 738f)
                quadTo(40f, 676f, 40f, 590f)
                quadTo(40f, 512f, 89.5f, 452.5f)
                quadTo(139f, 393f, 217f, 381f)
                quadTo(237f, 284f, 311f, 222.5f)
                quadTo(385f, 161f, 482f, 161f)
                quadTo(595f, 161f, 671.5f, 242.5f)
                quadTo(748f, 324f, 748f, 438f)
                lineTo(748f, 462f)
                quadTo(820f, 460f, 870f, 508.5f)
                quadTo(920f, 557f, 920f, 631f)
                quadTo(920f, 700f, 870f, 750f)
                quadTo(820f, 800f, 751f, 800f)
                lineTo(510f, 800f)
                quadTo(486f, 800f, 468f, 782f)
                quadTo(450f, 764f, 450f, 740f)
                lineTo(450f, 482f)
                lineTo(367f, 565f)
                lineTo(324f, 522f)
                lineTo(480f, 366f)
                lineTo(636f, 522f)
                lineTo(593f, 565f)
                lineTo(510f, 482f)
                lineTo(510f, 740f)
                lineTo(751f, 740f)
                quadTo(796f, 740f, 828f, 708f)
                quadTo(860f, 676f, 860f, 631f)
                quadTo(860f, 586f, 828f, 554f)
                quadTo(796f, 522f, 751f, 522f)
                lineTo(688f, 522f)
                lineTo(688f, 438f)
                quadTo(688f, 349f, 627.5f, 285f)
                quadTo(567f, 221f, 478f, 221f)
                quadTo(389f, 221f, 328f, 285f)
                quadTo(267f, 349f, 267f, 438f)
                lineTo(248f, 438f)
                quadTo(186f, 438f, 143f, 481.5f)
                quadTo(100f, 525f, 100f, 589f)
                quadTo(100f, 651f, 143.93f, 695.5f)
                quadTo(187.86f, 740f, 250f, 740f)
                lineTo(390f, 740f)
                lineTo(390f, 800f)
                lineTo(250f, 800f)
                close()
                moveTo(480f, 510f)
                close()
            }
        }.build()
        return _CloudUpload!!
    }

@Suppress("ObjectPropertyName")
private var _CloudUpload: ImageVector? = null
