package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.NestCamIq: ImageVector
    get() {
        if (_NestCamIq != null) {
            return _NestCamIq!!
        }
        _NestCamIq = ImageVector.Builder(
            name = "NestCamIq",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(340f, 880f)
                quadTo(315f, 880f, 297.5f, 862.5f)
                quadTo(280f, 845f, 280f, 820f)
                lineTo(450f, 820f)
                lineTo(450f, 639f)
                quadTo(343f, 625f, 271.5f, 546f)
                quadTo(200f, 467f, 200f, 360f)
                quadTo(200f, 243f, 281.5f, 161.5f)
                quadTo(363f, 80f, 480f, 80f)
                quadTo(597f, 80f, 678.5f, 161.5f)
                quadTo(760f, 243f, 760f, 360f)
                quadTo(760f, 467f, 688.5f, 546f)
                quadTo(617f, 625f, 510f, 639f)
                lineTo(510f, 820f)
                lineTo(680f, 820f)
                quadTo(680f, 845f, 662.5f, 862.5f)
                quadTo(645f, 880f, 620f, 880f)
                lineTo(340f, 880f)
                close()
                moveTo(636f, 516f)
                quadTo(700f, 452f, 700f, 360f)
                quadTo(700f, 268f, 636f, 204f)
                quadTo(572f, 140f, 480f, 140f)
                quadTo(388f, 140f, 324f, 204f)
                quadTo(260f, 268f, 260f, 360f)
                quadTo(260f, 452f, 324f, 516f)
                quadTo(388f, 580f, 480f, 580f)
                quadTo(572f, 580f, 636f, 516f)
                close()
                moveTo(409f, 431f)
                quadTo(380f, 402f, 380f, 360f)
                quadTo(380f, 318f, 409f, 289f)
                quadTo(438f, 260f, 480f, 260f)
                quadTo(522f, 260f, 551f, 289f)
                quadTo(580f, 318f, 580f, 360f)
                quadTo(580f, 402f, 551f, 431f)
                quadTo(522f, 460f, 480f, 460f)
                quadTo(438f, 460f, 409f, 431f)
                close()
            }
        }.build()
        return _NestCamIq!!
    }

@Suppress("ObjectPropertyName")
private var _NestCamIq: ImageVector? = null
