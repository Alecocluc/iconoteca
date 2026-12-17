package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TvGen: ImageVector
    get() {
        if (_TvGen != null) {
            return _TvGen!!
        }
        _TvGen = ImageVector.Builder(
            name = "TvGen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 760f)
                lineTo(196f, 832f)
                quadTo(194f, 836f, 191.5f, 838f)
                quadTo(189f, 840f, 185f, 840f)
                lineTo(182f, 840f)
                quadTo(177f, 840f, 173.5f, 836.5f)
                quadTo(170f, 833f, 170f, 828f)
                lineTo(170f, 760f)
                lineTo(140f, 760f)
                quadTo(115f, 760f, 97.5f, 742.5f)
                quadTo(80f, 725f, 80f, 700f)
                lineTo(80f, 220f)
                quadTo(80f, 195f, 97.5f, 177.5f)
                quadTo(115f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(845f, 160f, 862.5f, 177.5f)
                quadTo(880f, 195f, 880f, 220f)
                lineTo(880f, 700f)
                quadTo(880f, 725f, 862.5f, 742.5f)
                quadTo(845f, 760f, 820f, 760f)
                lineTo(790f, 760f)
                lineTo(790f, 829f)
                quadTo(790f, 834f, 787f, 837f)
                quadTo(784f, 840f, 779f, 840f)
                lineTo(775f, 840f)
                quadTo(771f, 840f, 768.5f, 838f)
                quadTo(766f, 836f, 765f, 832f)
                lineTo(741f, 760f)
                lineTo(220f, 760f)
                close()
            }
        }.build()
        return _TvGen!!
    }

@Suppress("ObjectPropertyName")
private var _TvGen: ImageVector? = null
