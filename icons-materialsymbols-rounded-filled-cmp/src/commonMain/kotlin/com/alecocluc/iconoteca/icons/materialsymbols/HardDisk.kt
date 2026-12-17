package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.HardDisk: ImageVector
    get() {
        if (_HardDisk != null) {
            return _HardDisk!!
        }
        _HardDisk = ImageVector.Builder(
            name = "HardDisk",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(740f, 80f)
                quadTo(764f, 80f, 782f, 98f)
                quadTo(800f, 116f, 800f, 140f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(350f, 716f)
                lineTo(610f, 716f)
                quadTo(623f, 716f, 631.5f, 707.5f)
                quadTo(640f, 699f, 640f, 686f)
                quadTo(640f, 673f, 631.5f, 664.5f)
                quadTo(623f, 656f, 610f, 656f)
                lineTo(350f, 656f)
                quadTo(337f, 656f, 328.5f, 664.5f)
                quadTo(320f, 673f, 320f, 686f)
                quadTo(320f, 699f, 328.5f, 707.5f)
                quadTo(337f, 716f, 350f, 716f)
                close()
                moveTo(480f, 552f)
                quadTo(544f, 552f, 589.5f, 507f)
                quadTo(635f, 462f, 635f, 398f)
                quadTo(635f, 333f, 590f, 287.5f)
                quadTo(545f, 242f, 480f, 242f)
                quadTo(415f, 242f, 370f, 287.5f)
                quadTo(325f, 333f, 325f, 398f)
                quadTo(325f, 463f, 370f, 507.5f)
                quadTo(415f, 552f, 480f, 552f)
                close()
                moveTo(480f, 453f)
                quadTo(457f, 453f, 441f, 437f)
                quadTo(425f, 421f, 425f, 398f)
                quadTo(425f, 375f, 441f, 359f)
                quadTo(457f, 343f, 480f, 343f)
                quadTo(503f, 343f, 519f, 359f)
                quadTo(535f, 375f, 535f, 398f)
                quadTo(535f, 421f, 519f, 437f)
                quadTo(503f, 453f, 480f, 453f)
                close()
            }
        }.build()
        return _HardDisk!!
    }

@Suppress("ObjectPropertyName")
private var _HardDisk: ImageVector? = null
