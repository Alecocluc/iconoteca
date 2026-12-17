package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.TextAd: ImageVector
    get() {
        if (_TextAd != null) {
            return _TextAd!!
        }
        _TextAd = ImageVector.Builder(
            name = "TextAd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(240f, 670f)
                lineTo(720f, 670f)
                quadTo(732.75f, 670f, 741.38f, 661.32f)
                quadTo(750f, 652.65f, 750f, 639.82f)
                quadTo(750f, 627f, 741.38f, 618.5f)
                quadTo(732.75f, 610f, 720f, 610f)
                lineTo(240f, 610f)
                quadTo(227.25f, 610f, 218.63f, 618.68f)
                quadTo(210f, 627.35f, 210f, 640.18f)
                quadTo(210f, 653f, 218.63f, 661.5f)
                quadTo(227.25f, 670f, 240f, 670f)
                close()
                moveTo(240f, 510f)
                lineTo(720f, 510f)
                quadTo(732.75f, 510f, 741.38f, 501.32f)
                quadTo(750f, 492.65f, 750f, 479.82f)
                quadTo(750f, 467f, 741.38f, 458.5f)
                quadTo(732.75f, 450f, 720f, 450f)
                lineTo(240f, 450f)
                quadTo(227.25f, 450f, 218.63f, 458.68f)
                quadTo(210f, 467.35f, 210f, 480.18f)
                quadTo(210f, 493f, 218.63f, 501.5f)
                quadTo(227.25f, 510f, 240f, 510f)
                close()
                moveTo(240f, 350f)
                lineTo(558f, 350f)
                quadTo(570.75f, 350f, 579.38f, 341.32f)
                quadTo(588f, 332.65f, 588f, 319.82f)
                quadTo(588f, 307f, 579.38f, 298.5f)
                quadTo(570.75f, 290f, 558f, 290f)
                lineTo(240f, 290f)
                quadTo(227.25f, 290f, 218.63f, 298.68f)
                quadTo(210f, 307.35f, 210f, 320.18f)
                quadTo(210f, 333f, 218.63f, 341.5f)
                quadTo(227.25f, 350f, 240f, 350f)
                close()
            }
        }.build()
        return _TextAd!!
    }

@Suppress("ObjectPropertyName")
private var _TextAd: ImageVector? = null
