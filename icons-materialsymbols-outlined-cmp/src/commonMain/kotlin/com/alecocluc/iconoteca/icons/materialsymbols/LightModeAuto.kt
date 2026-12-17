package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.LightModeAuto: ImageVector
    get() {
        if (_LightModeAuto != null) {
            return _LightModeAuto!!
        }
        _LightModeAuto = ImageVector.Builder(
            name = "LightModeAuto",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(479f, 480f)
                close()
                moveTo(40f, 510f)
                lineTo(40f, 450f)
                lineTo(200f, 450f)
                lineTo(200f, 510f)
                lineTo(40f, 510f)
                close()
                moveTo(450f, 200f)
                lineTo(450f, 40f)
                lineTo(510f, 40f)
                lineTo(510f, 200f)
                lineTo(450f, 200f)
                close()
                moveTo(450f, 920f)
                lineTo(450f, 760f)
                lineTo(510f, 760f)
                lineTo(510f, 920f)
                lineTo(450f, 920f)
                close()
                moveTo(262f, 302f)
                lineTo(162f, 205f)
                lineTo(205f, 161f)
                lineTo(301f, 261f)
                lineTo(262f, 302f)
                close()
                moveTo(756f, 798f)
                lineTo(658f, 698f)
                lineTo(699f, 657f)
                lineTo(798f, 755f)
                lineTo(756f, 798f)
                close()
                moveTo(205f, 798f)
                lineTo(162f, 755f)
                lineTo(261f, 657f)
                lineTo(303f, 699f)
                lineTo(205f, 798f)
                close()
                moveTo(480f, 680f)
                quadTo(397f, 680f, 338.5f, 621.5f)
                quadTo(280f, 563f, 280f, 480f)
                quadTo(280f, 397f, 338.5f, 338.5f)
                quadTo(397f, 280f, 480f, 280f)
                quadTo(502f, 280f, 522f, 284.5f)
                quadTo(542f, 289f, 561f, 297f)
                lineTo(539f, 353f)
                quadTo(525f, 347f, 510.5f, 343.5f)
                quadTo(496f, 340f, 480f, 340f)
                quadTo(422f, 340f, 381f, 381f)
                quadTo(340f, 422f, 340f, 480f)
                quadTo(340f, 538f, 381f, 579f)
                quadTo(422f, 620f, 480f, 620f)
                quadTo(531f, 620f, 570f, 587.5f)
                quadTo(609f, 555f, 618f, 506f)
                lineTo(678f, 506f)
                quadTo(668f, 580f, 612f, 630f)
                quadTo(556f, 680f, 480f, 680f)
                close()
                moveTo(567f, 446f)
                lineTo(717f, 61f)
                lineTo(770f, 61f)
                lineTo(920f, 446f)
                lineTo(864f, 446f)
                lineTo(821f, 334f)
                lineTo(666f, 334f)
                lineTo(623f, 446f)
                lineTo(567f, 446f)
                close()
                moveTo(682f, 287f)
                lineTo(805f, 287f)
                lineTo(751f, 139f)
                lineTo(736f, 139f)
                lineTo(682f, 287f)
                close()
            }
        }.build()
        return _LightModeAuto!!
    }

@Suppress("ObjectPropertyName")
private var _LightModeAuto: ImageVector? = null
