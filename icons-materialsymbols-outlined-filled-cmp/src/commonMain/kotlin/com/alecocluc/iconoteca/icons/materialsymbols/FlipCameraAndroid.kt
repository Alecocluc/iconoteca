package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FlipCameraAndroid: ImageVector
    get() {
        if (_FlipCameraAndroid != null) {
            return _FlipCameraAndroid!!
        }
        _FlipCameraAndroid = ImageVector.Builder(
            name = "FlipCameraAndroid",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(340f, 880f, 232f, 794f)
                quadTo(124f, 708f, 93f, 571f)
                lineTo(154f, 571f)
                quadTo(184f, 682f, 274.5f, 751f)
                quadTo(365f, 820f, 480f, 820f)
                quadTo(578f, 820f, 660.5f, 769.5f)
                quadTo(743f, 719f, 788f, 632f)
                lineTo(657f, 632f)
                lineTo(657f, 571f)
                lineTo(880f, 571f)
                lineTo(880f, 800f)
                lineTo(821f, 800f)
                lineTo(821f, 691f)
                quadTo(764f, 779f, 674f, 829.5f)
                quadTo(584f, 880f, 480f, 880f)
                close()
                moveTo(409f, 551f)
                quadTo(379f, 521f, 379f, 479f)
                quadTo(379f, 437f, 409f, 407f)
                quadTo(439f, 377f, 481f, 377f)
                quadTo(523f, 377f, 553f, 407f)
                quadTo(583f, 437f, 583f, 479f)
                quadTo(583f, 521f, 553f, 551f)
                quadTo(523f, 581f, 481f, 581f)
                quadTo(439f, 581f, 409f, 551f)
                close()
                moveTo(80f, 388f)
                lineTo(80f, 160f)
                lineTo(140f, 160f)
                lineTo(140f, 267f)
                quadTo(197f, 179f, 286.5f, 129.5f)
                quadTo(376f, 80f, 480f, 80f)
                quadTo(620f, 80f, 728.5f, 165.5f)
                quadTo(837f, 251f, 868f, 388f)
                lineTo(807f, 388f)
                quadTo(777f, 277f, 686f, 208f)
                quadTo(595f, 139f, 480f, 139f)
                quadTo(383f, 139f, 301f, 190f)
                quadTo(219f, 241f, 173f, 327f)
                lineTo(304f, 327f)
                lineTo(304f, 388f)
                lineTo(80f, 388f)
                close()
            }
        }.build()
        return _FlipCameraAndroid!!
    }

@Suppress("ObjectPropertyName")
private var _FlipCameraAndroid: ImageVector? = null
