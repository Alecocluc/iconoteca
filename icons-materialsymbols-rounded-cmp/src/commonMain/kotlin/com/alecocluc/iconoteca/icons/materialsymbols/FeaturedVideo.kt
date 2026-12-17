package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FeaturedVideo: ImageVector
    get() {
        if (_FeaturedVideo != null) {
            return _FeaturedVideo!!
        }
        _FeaturedVideo = ImageVector.Builder(
            name = "FeaturedVideo",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 552f)
                lineTo(525f, 552f)
                quadTo(537.75f, 552f, 546.38f, 543.37f)
                quadTo(555f, 534.75f, 555f, 522f)
                lineTo(555f, 304f)
                quadTo(555f, 291.25f, 546.38f, 282.62f)
                quadTo(537.75f, 274f, 525f, 274f)
                lineTo(224f, 274f)
                quadTo(211.25f, 274f, 202.63f, 282.62f)
                quadTo(194f, 291.25f, 194f, 304f)
                lineTo(194f, 522f)
                quadTo(194f, 534.75f, 202.63f, 543.37f)
                quadTo(211.25f, 552f, 224f, 552f)
                close()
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
            }
        }.build()
        return _FeaturedVideo!!
    }

@Suppress("ObjectPropertyName")
private var _FeaturedVideo: ImageVector? = null
