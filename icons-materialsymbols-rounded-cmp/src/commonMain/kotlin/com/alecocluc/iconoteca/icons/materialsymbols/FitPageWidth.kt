package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FitPageWidth: ImageVector
    get() {
        if (_FitPageWidth != null) {
            return _FitPageWidth!!
        }
        _FitPageWidth = ImageVector.Builder(
            name = "FitPageWidth",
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
                moveTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                close()
                moveTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(140f, 220f)
                close()
                moveTo(336f, 540f)
                lineTo(336f, 420f)
                quadTo(336f, 410.08f, 326.5f, 406.54f)
                quadTo(317f, 403f, 310f, 410f)
                lineTo(261f, 459f)
                quadTo(252f, 468f, 252f, 480f)
                quadTo(252f, 492f, 261f, 501f)
                lineTo(310f, 550f)
                quadTo(317f, 557f, 326.5f, 553.46f)
                quadTo(336f, 549.92f, 336f, 540f)
                close()
                moveTo(699f, 459f)
                lineTo(650f, 410f)
                quadTo(643f, 403f, 633.5f, 406.54f)
                quadTo(624f, 410.08f, 624f, 420f)
                lineTo(624f, 540f)
                quadTo(624f, 549.92f, 633.5f, 553.46f)
                quadTo(643f, 557f, 650f, 550f)
                lineTo(699f, 501f)
                quadTo(708f, 492f, 708f, 480f)
                quadTo(708f, 468f, 699f, 459f)
                close()
            }
        }.build()
        return _FitPageWidth!!
    }

@Suppress("ObjectPropertyName")
private var _FitPageWidth: ImageVector? = null
