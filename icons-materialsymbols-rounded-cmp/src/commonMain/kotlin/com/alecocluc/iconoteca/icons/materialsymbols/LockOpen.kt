package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.LockOpen: ImageVector
    get() {
        if (_LockOpen != null) {
            return _LockOpen!!
        }
        _LockOpen = ImageVector.Builder(
            name = "LockOpen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 880f)
                quadTo(195.25f, 880f, 177.63f, 862.37f)
                quadTo(160f, 844.75f, 160f, 820f)
                lineTo(160f, 386f)
                quadTo(160f, 361.25f, 177.63f, 343.62f)
                quadTo(195.25f, 326f, 220f, 326f)
                lineTo(610f, 326f)
                lineTo(610f, 230f)
                quadTo(610f, 175.83f, 572.08f, 137.92f)
                quadTo(534.17f, 100f, 480f, 100f)
                quadTo(432.4f, 100f, 396.7f, 130f)
                quadTo(361f, 160f, 352f, 205f)
                quadTo(350f, 216f, 341f, 223f)
                quadTo(332f, 230f, 320.28f, 230f)
                quadTo(307f, 230f, 299f, 220f)
                quadTo(291f, 210f, 293f, 197f)
                quadTo(304f, 130f, 356.5f, 85f)
                quadTo(409f, 40f, 480f, 40f)
                quadTo(558.85f, 40f, 614.42f, 95.58f)
                quadTo(670f, 151.15f, 670f, 230f)
                lineTo(670f, 326f)
                lineTo(740f, 326f)
                quadTo(764.75f, 326f, 782.38f, 343.62f)
                quadTo(800f, 361.25f, 800f, 386f)
                lineTo(800f, 820f)
                quadTo(800f, 844.75f, 782.38f, 862.37f)
                quadTo(764.75f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 386f)
                lineTo(220f, 386f)
                lineTo(220f, 820f)
                close()
                moveTo(534.5f, 657.97f)
                quadTo(557f, 635.94f, 557f, 605f)
                quadTo(557f, 575f, 534.33f, 550.5f)
                quadTo(511.66f, 526f, 479.83f, 526f)
                quadTo(448f, 526f, 425.5f, 550.5f)
                quadTo(403f, 575f, 403f, 605.5f)
                quadTo(403f, 636f, 425.67f, 658f)
                quadTo(448.34f, 680f, 480.17f, 680f)
                quadTo(512f, 680f, 534.5f, 657.97f)
                close()
                moveTo(220f, 820f)
                lineTo(220f, 386f)
                lineTo(220f, 820f)
                close()
            }
        }.build()
        return _LockOpen!!
    }

@Suppress("ObjectPropertyName")
private var _LockOpen: ImageVector? = null
