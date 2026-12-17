package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MailLock: ImageVector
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
                moveTo(480f, 433f)
                lineTo(179f, 244f)
                quadTo(166f, 236f, 153f, 243.55f)
                quadTo(140f, 251.1f, 140f, 266.2f)
                quadTo(140f, 273f, 143.5f, 278f)
                quadTo(147f, 283f, 152f, 287f)
                lineTo(464f, 487f)
                quadTo(471.5f, 492f, 479.75f, 492f)
                quadTo(488f, 492f, 496f, 487f)
                lineTo(808f, 287f)
                quadTo(813f, 283f, 816.5f, 278f)
                quadTo(820f, 273f, 820f, 266.2f)
                quadTo(820f, 251.1f, 807f, 243.55f)
                quadTo(794f, 236f, 781f, 244f)
                lineTo(480f, 433f)
                close()
                moveTo(765f, 800f)
                quadTo(751f, 800f, 740.5f, 789.5f)
                quadTo(730f, 779f, 730f, 765f)
                lineTo(730f, 645f)
                quadTo(730f, 630.12f, 742f, 620.06f)
                quadTo(754f, 610f, 770f, 610f)
                lineTo(770f, 565f)
                quadTo(770f, 534.06f, 792.04f, 512.03f)
                quadTo(814.09f, 490f, 845.04f, 490f)
                quadTo(876f, 490f, 898f, 512.03f)
                quadTo(920f, 534.06f, 920f, 565f)
                lineTo(920f, 610f)
                quadTo(936f, 610f, 948f, 620.06f)
                quadTo(960f, 630.12f, 960f, 645f)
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
                moveTo(143f, 800f)
                quadTo(117.01f, 800f, 98.51f, 783f)
                quadTo(80f, 766f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 195.25f, 97.63f, 177.62f)
                quadTo(115.25f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844.75f, 160f, 862.38f, 177.62f)
                quadTo(880f, 195.25f, 880f, 220f)
                lineTo(880f, 400f)
                quadTo(880f, 412.75f, 871.38f, 421.37f)
                quadTo(862.75f, 430f, 850f, 430f)
                quadTo(775.3f, 430f, 722.65f, 482.65f)
                quadTo(670f, 535.3f, 670f, 610f)
                lineTo(670f, 770f)
                quadTo(670f, 782.75f, 661.38f, 791.37f)
                quadTo(652.75f, 800f, 640f, 800f)
                lineTo(143f, 800f)
                close()
            }
        }.build()
        return _MailLock!!
    }

@Suppress("ObjectPropertyName")
private var _MailLock: ImageVector? = null
