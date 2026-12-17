package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.VideogameAsset: ImageVector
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
                moveTo(140f, 720f)
                quadTo(116f, 720f, 98f, 702f)
                quadTo(80f, 684f, 80f, 660f)
                lineTo(80f, 300f)
                quadTo(80f, 276f, 98f, 258f)
                quadTo(116f, 240f, 140f, 240f)
                lineTo(820f, 240f)
                quadTo(844f, 240f, 862f, 258f)
                quadTo(880f, 276f, 880f, 300f)
                lineTo(880f, 660f)
                quadTo(880f, 684f, 862f, 702f)
                quadTo(844f, 720f, 820f, 720f)
                lineTo(140f, 720f)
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
                moveTo(624.5f, 582.5f)
                quadTo(638f, 569f, 638f, 551f)
                quadTo(638f, 533f, 624.5f, 519.5f)
                quadTo(611f, 506f, 593f, 506f)
                quadTo(575f, 506f, 561.5f, 519.5f)
                quadTo(548f, 533f, 548f, 551f)
                quadTo(548f, 569f, 561.5f, 582.5f)
                quadTo(575f, 596f, 593f, 596f)
                quadTo(611f, 596f, 624.5f, 582.5f)
                close()
                moveTo(714.5f, 439.5f)
                quadTo(728f, 426f, 728f, 408f)
                quadTo(728f, 390f, 714.5f, 376.5f)
                quadTo(701f, 363f, 683f, 363f)
                quadTo(665f, 363f, 651.5f, 376.5f)
                quadTo(638f, 390f, 638f, 408f)
                quadTo(638f, 426f, 651.5f, 439.5f)
                quadTo(665f, 453f, 683f, 453f)
                quadTo(701f, 453f, 714.5f, 439.5f)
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
