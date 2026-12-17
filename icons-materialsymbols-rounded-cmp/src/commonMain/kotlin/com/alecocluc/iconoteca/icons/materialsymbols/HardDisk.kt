package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.HardDisk: ImageVector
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
                moveTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                close()
                moveTo(350f, 716f)
                lineTo(610f, 716f)
                quadTo(622.75f, 716f, 631.38f, 707.32f)
                quadTo(640f, 698.65f, 640f, 685.82f)
                quadTo(640f, 673f, 631.38f, 664.5f)
                quadTo(622.75f, 656f, 610f, 656f)
                lineTo(350f, 656f)
                quadTo(337.25f, 656f, 328.63f, 664.68f)
                quadTo(320f, 673.35f, 320f, 686.18f)
                quadTo(320f, 699f, 328.63f, 707.5f)
                quadTo(337.25f, 716f, 350f, 716f)
                close()
                moveTo(479.5f, 552f)
                quadTo(544f, 552f, 589.5f, 506.76f)
                quadTo(635f, 461.52f, 635f, 398f)
                quadTo(635f, 333f, 590f, 287.5f)
                quadTo(545f, 242f, 480f, 242f)
                quadTo(415f, 242f, 370f, 287.5f)
                quadTo(325f, 333f, 325f, 398f)
                quadTo(325f, 463f, 370f, 507.5f)
                quadTo(415f, 552f, 479.5f, 552f)
                close()
                moveTo(480f, 453f)
                quadTo(456.63f, 453f, 440.81f, 437.19f)
                quadTo(425f, 421.37f, 425f, 398f)
                quadTo(425f, 374.62f, 440.81f, 358.81f)
                quadTo(456.63f, 343f, 480f, 343f)
                quadTo(503.38f, 343f, 519.19f, 358.81f)
                quadTo(535f, 374.62f, 535f, 398f)
                quadTo(535f, 421.37f, 519.19f, 437.19f)
                quadTo(503.38f, 453f, 480f, 453f)
                close()
                moveTo(480f, 398f)
                close()
            }
        }.build()
        return _HardDisk!!
    }

@Suppress("ObjectPropertyName")
private var _HardDisk: ImageVector? = null
