package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.QuestionMark: ImageVector
    get() {
        if (_QuestionMark != null) {
            return _QuestionMark!!
        }
        _QuestionMark = ImageVector.Builder(
            name = "QuestionMark",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(593f, 313.37f)
                quadTo(593f, 265f, 561.76f, 236.5f)
                quadTo(530.52f, 208f, 479f, 208f)
                quadTo(447.19f, 208f, 421.42f, 222.03f)
                quadTo(395.65f, 236.06f, 377f, 263f)
                quadTo(366f, 279f, 347.5f, 283f)
                quadTo(329f, 287f, 312f, 278f)
                quadTo(293f, 267f, 289f, 251f)
                quadTo(285f, 235f, 297f, 216f)
                quadTo(327f, 170f, 374.62f, 145f)
                quadTo(422.24f, 120f, 479f, 120f)
                quadTo(573f, 120f, 630f, 172.24f)
                quadTo(687f, 224.47f, 687f, 309f)
                quadTo(687f, 355f, 667f, 394f)
                quadTo(647f, 433f, 601f, 478f)
                quadTo(564f, 513f, 551f, 533.72f)
                quadTo(538f, 554.44f, 534f, 581f)
                quadTo(531f, 602f, 516f, 616f)
                quadTo(501f, 630f, 481.2f, 630f)
                quadTo(461.41f, 630f, 447.2f, 616.5f)
                quadTo(433f, 603f, 433f, 585f)
                quadTo(433f, 551f, 451f, 519f)
                quadTo(469f, 487f, 506.36f, 452.78f)
                quadTo(554f, 410f, 573.5f, 378f)
                quadTo(593f, 346f, 593f, 313.37f)
                close()
                moveTo(478.91f, 880f)
                quadTo(450f, 880f, 429.5f, 859.41f)
                quadTo(409f, 838.82f, 409f, 809.91f)
                quadTo(409f, 781f, 429.59f, 760.5f)
                quadTo(450.18f, 740f, 479.09f, 740f)
                quadTo(508f, 740f, 528.5f, 760.59f)
                quadTo(549f, 781.18f, 549f, 810.09f)
                quadTo(549f, 839f, 528.41f, 859.5f)
                quadTo(507.82f, 880f, 478.91f, 880f)
                close()
            }
        }.build()
        return _QuestionMark!!
    }

@Suppress("ObjectPropertyName")
private var _QuestionMark: ImageVector? = null
