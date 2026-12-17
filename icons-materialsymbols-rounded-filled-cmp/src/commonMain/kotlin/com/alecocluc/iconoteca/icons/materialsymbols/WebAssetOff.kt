package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.WebAssetOff: ImageVector
    get() {
        if (_WebAssetOff != null) {
            return _WebAssetOff!!
        }
        _WebAssetOff = ImageVector.Builder(
            name = "WebAssetOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(115.25f, 800f, 97.63f, 782.37f)
                quadTo(80f, 764.75f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 195.25f, 97.63f, 177.62f)
                quadTo(115.25f, 160f, 140f, 160f)
                lineTo(160f, 160f)
                lineTo(160f, 246f)
                lineTo(47f, 133f)
                quadTo(38f, 123.93f, 38f, 111.47f)
                quadTo(38f, 99f, 47.05f, 90f)
                quadTo(56.11f, 81f, 68.55f, 81f)
                quadTo(81f, 81f, 90f, 90f)
                lineTo(855f, 855f)
                quadTo(864f, 864f, 864f, 876f)
                quadTo(864f, 888f, 854.95f, 897f)
                quadTo(845.89f, 906f, 833.45f, 906f)
                quadTo(821f, 906f, 812f, 897f)
                lineTo(714f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(654f, 740f)
                lineTo(218f, 304f)
                lineTo(140f, 304f)
                lineTo(140f, 740f)
                close()
                moveTo(880f, 220f)
                lineTo(880f, 732f)
                quadTo(880f, 747f, 870.68f, 754.5f)
                quadTo(861.36f, 762f, 850.18f, 762f)
                quadTo(839f, 762f, 829.5f, 754.32f)
                quadTo(820f, 746.63f, 820f, 732f)
                lineTo(820f, 304f)
                lineTo(415f, 304f)
                quadTo(402.56f, 304f, 391.28f, 299f)
                quadTo(380f, 294f, 372f, 286f)
                lineTo(297f, 211f)
                quadTo(290.08f, 203.19f, 288.54f, 194.59f)
                quadTo(287f, 186f, 290f, 178f)
                quadTo(293f, 170f, 300.5f, 165f)
                quadTo(308f, 160f, 318f, 160f)
                lineTo(820f, 160f)
                quadTo(844.75f, 160f, 862.38f, 177.62f)
                quadTo(880f, 195.25f, 880f, 220f)
                close()
            }
        }.build()
        return _WebAssetOff!!
    }

@Suppress("ObjectPropertyName")
private var _WebAssetOff: ImageVector? = null
