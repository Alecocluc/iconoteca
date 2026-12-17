package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.VideogameAsset: ImageVector
    get() {
        if (_VideogameAsset != null) {
            return _VideogameAsset!!
        }
        _VideogameAsset = ImageVector.Builder(
            name = "VideogameAsset",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 720f)
                lineTo(80f, 240f)
                lineTo(880f, 240f)
                lineTo(880f, 720f)
                lineTo(80f, 720f)
                close()
                moveTo(140f, 660f)
                lineTo(820f, 660f)
                lineTo(820f, 300f)
                lineTo(140f, 300f)
                lineTo(140f, 660f)
                close()
                moveTo(290f, 614f)
                lineTo(350f, 614f)
                lineTo(350f, 510f)
                lineTo(454f, 510f)
                lineTo(454f, 450f)
                lineTo(350f, 450f)
                lineTo(350f, 346f)
                lineTo(290f, 346f)
                lineTo(290f, 450f)
                lineTo(186f, 450f)
                lineTo(186f, 510f)
                lineTo(290f, 510f)
                lineTo(290f, 614f)
                close()
                moveTo(625f, 582.82f)
                quadTo(638f, 569.65f, 638f, 550.82f)
                quadTo(638f, 532f, 624.82f, 519f)
                quadTo(611.65f, 506f, 592.82f, 506f)
                quadTo(574f, 506f, 561f, 519.18f)
                quadTo(548f, 532.35f, 548f, 551.18f)
                quadTo(548f, 570f, 561.18f, 583f)
                quadTo(574.35f, 596f, 593.18f, 596f)
                quadTo(612f, 596f, 625f, 582.82f)
                close()
                moveTo(715f, 439.82f)
                quadTo(728f, 426.65f, 728f, 407.82f)
                quadTo(728f, 389f, 714.82f, 376f)
                quadTo(701.65f, 363f, 682.82f, 363f)
                quadTo(664f, 363f, 651f, 376.18f)
                quadTo(638f, 389.35f, 638f, 408.18f)
                quadTo(638f, 427f, 651.18f, 440f)
                quadTo(664.35f, 453f, 683.18f, 453f)
                quadTo(702f, 453f, 715f, 439.82f)
                close()
                moveTo(140f, 660f)
                lineTo(140f, 300f)
                lineTo(140f, 660f)
                close()
            }
        }.build()
        return _VideogameAsset!!
    }

@Suppress("ObjectPropertyName")
private var _VideogameAsset: ImageVector? = null
