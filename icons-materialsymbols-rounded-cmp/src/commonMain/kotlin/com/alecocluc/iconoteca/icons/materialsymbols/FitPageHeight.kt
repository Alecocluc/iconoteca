package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FitPageHeight: ImageVector
    get() {
        if (_FitPageHeight != null) {
            return _FitPageHeight!!
        }
        _FitPageHeight = ImageVector.Builder(
            name = "FitPageHeight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(740f, 80f)
                quadTo(764f, 80f, 782f, 98f)
                quadTo(800f, 116f, 800f, 140f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(740f, 820f)
                lineTo(740f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(740f, 820f)
                close()
                moveTo(740f, 140f)
                lineTo(220f, 140f)
                lineTo(740f, 140f)
                close()
                moveTo(420f, 336f)
                lineTo(540f, 336f)
                quadTo(549.92f, 336f, 553.46f, 326.5f)
                quadTo(557f, 317f, 550f, 310f)
                lineTo(501f, 261f)
                quadTo(492f, 252f, 480f, 252f)
                quadTo(468f, 252f, 459f, 261f)
                lineTo(410f, 310f)
                quadTo(403f, 317f, 406.54f, 326.5f)
                quadTo(410.08f, 336f, 420f, 336f)
                close()
                moveTo(501f, 699f)
                lineTo(550f, 650f)
                quadTo(557f, 643f, 553.46f, 633.5f)
                quadTo(549.92f, 624f, 540f, 624f)
                lineTo(420f, 624f)
                quadTo(410.08f, 624f, 406.54f, 633.5f)
                quadTo(403f, 643f, 410f, 650f)
                lineTo(459f, 699f)
                quadTo(468f, 708f, 480f, 708f)
                quadTo(492f, 708f, 501f, 699f)
                close()
            }
        }.build()
        return _FitPageHeight!!
    }

@Suppress("ObjectPropertyName")
private var _FitPageHeight: ImageVector? = null
