package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Psychiatry: ImageVector
    get() {
        if (_Psychiatry != null) {
            return _Psychiatry!!
        }
        _Psychiatry = ImageVector.Builder(
            name = "Psychiatry",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(458.5f, 821.5f)
                quadTo(450f, 813f, 450f, 800f)
                lineTo(450f, 521f)
                lineTo(430f, 521f)
                quadTo(366f, 521f, 309.5f, 496.5f)
                quadTo(253f, 472f, 209f, 427f)
                quadTo(165f, 382f, 142.5f, 323f)
                quadTo(120f, 264f, 120f, 200f)
                lineTo(120f, 150f)
                quadTo(120f, 137f, 128.5f, 128.5f)
                quadTo(137f, 120f, 150f, 120f)
                lineTo(198f, 120f)
                quadTo(260f, 120f, 317f, 144.5f)
                quadTo(374f, 169f, 419f, 214f)
                quadTo(452f, 248f, 473.5f, 290f)
                quadTo(495f, 332f, 504f, 379f)
                quadTo(512f, 367f, 521f, 356f)
                quadTo(530f, 345f, 540f, 334f)
                quadTo(585f, 289f, 642f, 264.5f)
                quadTo(699f, 240f, 762f, 240f)
                lineTo(810f, 240f)
                quadTo(823f, 240f, 831.5f, 248.5f)
                quadTo(840f, 257f, 840f, 270f)
                lineTo(840f, 320f)
                quadTo(840f, 384f, 816f, 443f)
                quadTo(792f, 502f, 748f, 547f)
                quadTo(703f, 592f, 646.5f, 616f)
                quadTo(590f, 640f, 528f, 640f)
                lineTo(510f, 640f)
                lineTo(510f, 800f)
                quadTo(510f, 813f, 501.5f, 821.5f)
                quadTo(493f, 830f, 480f, 830f)
                quadTo(467f, 830f, 458.5f, 821.5f)
                close()
            }
        }.build()
        return _Psychiatry!!
    }

@Suppress("ObjectPropertyName")
private var _Psychiatry: ImageVector? = null
