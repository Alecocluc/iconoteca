package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AndroidCell5BarPlus: ImageVector
    get() {
        if (_AndroidCell5BarPlus != null) {
            return _AndroidCell5BarPlus!!
        }
        _AndroidCell5BarPlus = ImageVector.Builder(
            name = "AndroidCell5BarPlus",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 800f)
                lineTo(40f, 575f)
                lineTo(140f, 575f)
                lineTo(140f, 800f)
                lineTo(40f, 800f)
                close()
                moveTo(235f, 800f)
                lineTo(235f, 492f)
                lineTo(335f, 492f)
                lineTo(335f, 800f)
                lineTo(235f, 800f)
                close()
                moveTo(430f, 800f)
                lineTo(430f, 367f)
                lineTo(530f, 367f)
                lineTo(530f, 800f)
                lineTo(430f, 800f)
                close()
                moveTo(920f, 512f)
                quadTo(896f, 502f, 871f, 498.5f)
                quadTo(846f, 495f, 820f, 497f)
                lineTo(820f, 160f)
                lineTo(920f, 160f)
                lineTo(920f, 512f)
                close()
                moveTo(625f, 285f)
                lineTo(725f, 285f)
                lineTo(725f, 530f)
                quadTo(692f, 552f, 669f, 585f)
                quadTo(646f, 618f, 636f, 658f)
                lineTo(625f, 658f)
                lineTo(625f, 285f)
                close()
                moveTo(810f, 816f)
                lineTo(810f, 736f)
                lineTo(730f, 736f)
                lineTo(730f, 676f)
                lineTo(810f, 676f)
                lineTo(810f, 596f)
                lineTo(870f, 596f)
                lineTo(870f, 676f)
                lineTo(950f, 676f)
                lineTo(950f, 736f)
                lineTo(870f, 736f)
                lineTo(870f, 816f)
                lineTo(810f, 816f)
                close()
            }
        }.build()
        return _AndroidCell5BarPlus!!
    }

@Suppress("ObjectPropertyName")
private var _AndroidCell5BarPlus: ImageVector? = null
