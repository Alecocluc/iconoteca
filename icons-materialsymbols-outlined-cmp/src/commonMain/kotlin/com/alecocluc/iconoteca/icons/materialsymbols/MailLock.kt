package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MailLock: ImageVector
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
                moveTo(143f, 800f)
                quadTo(118f, 800f, 99f, 781.5f)
                quadTo(80f, 763f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 197f, 98f, 178.5f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(843f, 160f, 861.5f, 178.5f)
                quadTo(880f, 197f, 880f, 220f)
                lineTo(880f, 430f)
                lineTo(820f, 430f)
                lineTo(820f, 280f)
                lineTo(480f, 497f)
                lineTo(140f, 280f)
                lineTo(140f, 740f)
                lineTo(670f, 740f)
                lineTo(670f, 800f)
                lineTo(143f, 800f)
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
                moveTo(765f, 800f)
                quadTo(751f, 800f, 740.5f, 789.5f)
                quadTo(730f, 779f, 730f, 765f)
                lineTo(730f, 645f)
                quadTo(730f, 631f, 741.5f, 620.5f)
                quadTo(753f, 610f, 770f, 610f)
                lineTo(770f, 565f)
                quadTo(770f, 534.06f, 792.04f, 512.03f)
                quadTo(814.09f, 490f, 845.04f, 490f)
                quadTo(876f, 490f, 898f, 512.03f)
                quadTo(920f, 534.06f, 920f, 565f)
                lineTo(920f, 610f)
                quadTo(937f, 610f, 948.5f, 620.5f)
                quadTo(960f, 631f, 960f, 645f)
                lineTo(960f, 765f)
                quadTo(960f, 779f, 949.5f, 789.5f)
                quadTo(939f, 800f, 925f, 800f)
                lineTo(765f, 800f)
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
