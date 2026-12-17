package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Highlight: ImageVector
    get() {
        if (_Highlight != null) {
            return _Highlight!!
        }
        _Highlight = ImageVector.Builder(
            name = "Highlight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(204f, 284f)
                lineTo(161f, 242f)
                quadTo(152f, 233f, 152f, 221f)
                quadTo(152f, 209f, 160.61f, 200f)
                quadTo(170f, 191f, 182.5f, 191f)
                quadTo(195f, 191f, 204f, 200f)
                lineTo(246f, 242f)
                quadTo(254f, 251f, 254.5f, 263.1f)
                quadTo(255f, 275.2f, 246f, 284f)
                quadTo(237f, 293f, 225f, 292.5f)
                quadTo(213f, 292f, 204f, 284f)
                close()
                moveTo(450f, 170f)
                lineTo(450f, 110f)
                quadTo(450f, 97.25f, 458.68f, 88.62f)
                quadTo(467.35f, 80f, 480.18f, 80f)
                quadTo(493f, 80f, 501.5f, 88.62f)
                quadTo(510f, 97.25f, 510f, 110f)
                lineTo(510f, 170f)
                quadTo(510f, 182.75f, 501.32f, 191.37f)
                quadTo(492.65f, 200f, 479.82f, 200f)
                quadTo(467f, 200f, 458.5f, 191.37f)
                quadTo(450f, 182.75f, 450f, 170f)
                close()
                moveTo(714f, 243f)
                lineTo(757f, 200f)
                quadTo(766f, 192f, 778.1f, 192f)
                quadTo(790.2f, 192f, 799f, 201f)
                quadTo(808f, 210f, 808f, 222f)
                quadTo(808f, 234f, 799f, 243f)
                lineTo(756f, 286f)
                quadTo(747f, 295f, 735f, 295f)
                quadTo(723f, 295f, 714f, 286.39f)
                quadTo(705f, 277f, 705f, 264.43f)
                quadTo(705f, 251.87f, 714f, 243f)
                close()
                moveTo(360f, 820f)
                lineTo(360f, 680f)
                lineTo(258f, 578f)
                quadTo(250f, 570f, 245f, 558.72f)
                quadTo(240f, 547.44f, 240f, 535f)
                lineTo(240f, 420f)
                quadTo(240f, 395.25f, 257.63f, 377.62f)
                quadTo(275.25f, 360f, 300f, 360f)
                lineTo(660f, 360f)
                quadTo(684.75f, 360f, 702.38f, 377.62f)
                quadTo(720f, 395.25f, 720f, 420f)
                lineTo(720f, 535f)
                quadTo(720f, 547.44f, 715f, 558.72f)
                quadTo(710f, 570f, 702f, 578f)
                lineTo(600f, 680f)
                lineTo(600f, 820f)
                quadTo(600f, 844.75f, 582.38f, 862.37f)
                quadTo(564.75f, 880f, 540f, 880f)
                lineTo(420f, 880f)
                quadTo(395.25f, 880f, 377.63f, 862.37f)
                quadTo(360f, 844.75f, 360f, 820f)
                close()
                moveTo(420f, 820f)
                lineTo(540f, 820f)
                lineTo(540f, 655f)
                lineTo(660f, 535f)
                lineTo(660f, 420f)
                lineTo(300f, 420f)
                lineTo(300f, 535f)
                lineTo(420f, 655f)
                lineTo(420f, 820f)
                close()
                moveTo(480f, 620f)
                close()
            }
        }.build()
        return _Highlight!!
    }

@Suppress("ObjectPropertyName")
private var _Highlight: ImageVector? = null
