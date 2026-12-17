package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Mic: ImageVector
    get() {
        if (_Mic != null) {
            return _Mic!!
        }
        _Mic = ImageVector.Builder(
            name = "Mic",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(408f, 506.08f)
                quadTo(379f, 475.17f, 379f, 431f)
                lineTo(379f, 180f)
                quadTo(379f, 138.33f, 408.44f, 109.17f)
                quadTo(437.88f, 80f, 479.94f, 80f)
                quadTo(522f, 80f, 551.5f, 109.17f)
                quadTo(581f, 138.33f, 581f, 180f)
                lineTo(581f, 431f)
                quadTo(581f, 475.17f, 552f, 506.08f)
                quadTo(523f, 537f, 480f, 537f)
                quadTo(437f, 537f, 408f, 506.08f)
                close()
                moveTo(480f, 309f)
                close()
                moveTo(450f, 840f)
                lineTo(450f, 704f)
                quadTo(344f, 693f, 272f, 615f)
                quadTo(200f, 537f, 200f, 431f)
                lineTo(260f, 431f)
                quadTo(260f, 522f, 324.29f, 584f)
                quadTo(388.58f, 646f, 479.79f, 646f)
                quadTo(571f, 646f, 635.5f, 584f)
                quadTo(700f, 522f, 700f, 431f)
                lineTo(760f, 431f)
                quadTo(760f, 537f, 688f, 615f)
                quadTo(616f, 693f, 510f, 704f)
                lineTo(510f, 840f)
                lineTo(450f, 840f)
                close()
                moveTo(509.5f, 463.5f)
                quadTo(521f, 450f, 521f, 431f)
                lineTo(521f, 180f)
                quadTo(521f, 163f, 509.21f, 151.5f)
                quadTo(497.42f, 140f, 480f, 140f)
                quadTo(462.58f, 140f, 450.79f, 151.5f)
                quadTo(439f, 163f, 439f, 180f)
                lineTo(439f, 431f)
                quadTo(439f, 450f, 450.5f, 463.5f)
                quadTo(462f, 477f, 480f, 477f)
                quadTo(498f, 477f, 509.5f, 463.5f)
                close()
            }
        }.build()
        return _Mic!!
    }

@Suppress("ObjectPropertyName")
private var _Mic: ImageVector? = null
