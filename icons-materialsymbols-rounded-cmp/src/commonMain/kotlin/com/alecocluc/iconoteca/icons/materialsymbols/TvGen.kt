package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.TvGen: ImageVector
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
                quadTo(194f, 836f, 191.39f, 838f)
                quadTo(188.78f, 840f, 185.13f, 840f)
                lineTo(182f, 840f)
                quadTo(177.2f, 840f, 173.6f, 836.4f)
                quadTo(170f, 832.8f, 170f, 828f)
                lineTo(170f, 760f)
                lineTo(140f, 760f)
                quadTo(115.25f, 760f, 97.63f, 742.37f)
                quadTo(80f, 724.75f, 80f, 700f)
                lineTo(80f, 220f)
                quadTo(80f, 195.25f, 97.63f, 177.62f)
                quadTo(115.25f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844.75f, 160f, 862.38f, 177.62f)
                quadTo(880f, 195.25f, 880f, 220f)
                lineTo(880f, 700f)
                quadTo(880f, 724.75f, 862.38f, 742.37f)
                quadTo(844.75f, 760f, 820f, 760f)
                lineTo(790f, 760f)
                lineTo(790f, 829f)
                quadTo(790f, 833.63f, 786.83f, 836.82f)
                quadTo(783.65f, 840f, 779.04f, 840f)
                lineTo(775f, 840f)
                quadTo(771f, 840f, 768.5f, 837.85f)
                quadTo(766f, 835.69f, 765f, 832f)
                lineTo(741f, 760f)
                lineTo(220f, 760f)
                close()
                moveTo(140f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 700f)
                close()
                moveTo(480f, 460f)
                close()
            }
        }.build()
        return _TvGen!!
    }

@Suppress("ObjectPropertyName")
private var _TvGen: ImageVector? = null
