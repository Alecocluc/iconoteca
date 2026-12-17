package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.CloudDone: ImageVector
    get() {
        if (_CloudDone != null) {
            return _CloudDone!!
        }
        _CloudDone = ImageVector.Builder(
            name = "CloudDone",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(412f, 681f)
                lineTo(642f, 451f)
                lineTo(602f, 411f)
                lineTo(413f, 600f)
                lineTo(313f, 500f)
                lineTo(272f, 541f)
                lineTo(412f, 681f)
                close()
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
                lineTo(251f, 800f)
                close()
                moveTo(251f, 740f)
                lineTo(751f, 740f)
                quadTo(796f, 740f, 828f, 708f)
                quadTo(860f, 676f, 860f, 631f)
                quadTo(860f, 586f, 828f, 554f)
                quadTo(796f, 522f, 751f, 522f)
                lineTo(688f, 522f)
                lineTo(688f, 438f)
                quadTo(688f, 347f, 627f, 284f)
                quadTo(566f, 221f, 478f, 221f)
                quadTo(390f, 221f, 328.5f, 284f)
                quadTo(267f, 347f, 267f, 438f)
                lineTo(248f, 438f)
                quadTo(186f, 438f, 143f, 481.5f)
                quadTo(100f, 525f, 100f, 589f)
                quadTo(100f, 652f, 144f, 696f)
                quadTo(188f, 740f, 251f, 740f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _CloudDone!!
    }

@Suppress("ObjectPropertyName")
private var _CloudDone: ImageVector? = null
