package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MailLock: ImageVector
    get() {
        if (_MailLock != null) {
            return _MailLock!!
        }
        _MailLock = ImageVector.Builder(
            name = "MailLock",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 430f)
                lineTo(820f, 430f)
                lineTo(820f, 280f)
                lineTo(480f, 497f)
                lineTo(140f, 280f)
                lineTo(140f, 740f)
                lineTo(670f, 740f)
                lineTo(670f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(480f, 433f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(480f, 433f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(730f, 800f)
                lineTo(730f, 610f)
                lineTo(770f, 610f)
                lineTo(770f, 565f)
                quadTo(770f, 534.06f, 792.04f, 512.03f)
                quadTo(814.09f, 490f, 845.04f, 490f)
                quadTo(876f, 490f, 898f, 512.03f)
                quadTo(920f, 534.06f, 920f, 565f)
                lineTo(920f, 610f)
                lineTo(960f, 610f)
                lineTo(960f, 800f)
                lineTo(730f, 800f)
                close()
                moveTo(800f, 610f)
                lineTo(890f, 610f)
                lineTo(890f, 565.09f)
                quadTo(890f, 546f, 877.09f, 533f)
                quadTo(864.18f, 520f, 845.09f, 520f)
                quadTo(826f, 520f, 813f, 532.94f)
                quadTo(800f, 545.87f, 800f, 565f)
                lineTo(800f, 610f)
                close()
            }
        }.build()
        return _MailLock!!
    }

@Suppress("ObjectPropertyName")
private var _MailLock: ImageVector? = null
