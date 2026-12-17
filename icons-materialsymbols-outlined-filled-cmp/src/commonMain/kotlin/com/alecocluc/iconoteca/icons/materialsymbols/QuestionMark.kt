package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.QuestionMark: ImageVector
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
                moveTo(431f, 630f)
                quadTo(432f, 558f, 447.5f, 525f)
                quadTo(463f, 492f, 506f, 453f)
                quadTo(548f, 415f, 570.5f, 382.5f)
                quadTo(593f, 350f, 593f, 313f)
                quadTo(593f, 268f, 563f, 238f)
                quadTo(533f, 208f, 479f, 208f)
                quadTo(427f, 208f, 399f, 237.5f)
                quadTo(371f, 267f, 358f, 299f)
                lineTo(274f, 262f)
                quadTo(296f, 203f, 348.5f, 161.5f)
                quadTo(401f, 120f, 479f, 120f)
                quadTo(579f, 120f, 633f, 175.5f)
                quadTo(687f, 231f, 687f, 309f)
                quadTo(687f, 357f, 666.5f, 396f)
                quadTo(646f, 435f, 601f, 478f)
                quadTo(552f, 525f, 542f, 550f)
                quadTo(532f, 575f, 531f, 630f)
                lineTo(431f, 630f)
                close()
                moveTo(479f, 880f)
                quadTo(450f, 880f, 429.5f, 859.5f)
                quadTo(409f, 839f, 409f, 810f)
                quadTo(409f, 781f, 429.5f, 760.5f)
                quadTo(450f, 740f, 479f, 740f)
                quadTo(508f, 740f, 528.5f, 760.5f)
                quadTo(549f, 781f, 549f, 810f)
                quadTo(549f, 839f, 528.5f, 859.5f)
                quadTo(508f, 880f, 479f, 880f)
                close()
            }
        }.build()
        return _QuestionMark!!
    }

@Suppress("ObjectPropertyName")
private var _QuestionMark: ImageVector? = null
