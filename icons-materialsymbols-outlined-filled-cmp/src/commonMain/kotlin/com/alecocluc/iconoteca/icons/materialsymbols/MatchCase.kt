package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MatchCase: ImageVector
    get() {
        if (_MatchCase != null) {
            return _MatchCase!!
        }
        _MatchCase = ImageVector.Builder(
            name = "MatchCase",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(150f, 700f)
                lineTo(311f, 260f)
                lineTo(364f, 260f)
                lineTo(526f, 700f)
                lineTo(474f, 700f)
                lineTo(431f, 579f)
                lineTo(244f, 579f)
                lineTo(201f, 700f)
                lineTo(150f, 700f)
                close()
                moveTo(260f, 535f)
                lineTo(415f, 535f)
                lineTo(338f, 318f)
                lineTo(336f, 318f)
                lineTo(260f, 535f)
                close()
                moveTo(666f, 710f)
                quadTo(615f, 710f, 582.5f, 684f)
                quadTo(550f, 658f, 550f, 614f)
                quadTo(550f, 567f, 585.5f, 538.5f)
                quadTo(621f, 510f, 678f, 510f)
                quadTo(704f, 510f, 726.5f, 514.5f)
                quadTo(749f, 519f, 765f, 527f)
                lineTo(765f, 509f)
                quadTo(765f, 471f, 744.5f, 450.5f)
                quadTo(724f, 430f, 685f, 430f)
                quadTo(662f, 430f, 642f, 438f)
                quadTo(622f, 446f, 605f, 463f)
                lineTo(574f, 435f)
                quadTo(598f, 412f, 624f, 401f)
                quadTo(650f, 390f, 685f, 390f)
                quadTo(747f, 390f, 778.5f, 421f)
                quadTo(810f, 452f, 810f, 514f)
                lineTo(810f, 700f)
                lineTo(766f, 700f)
                lineTo(766f, 658f)
                lineTo(762f, 658f)
                quadTo(746f, 684f, 718.5f, 697f)
                quadTo(691f, 710f, 666f, 710f)
                close()
                moveTo(666f, 672f)
                quadTo(702f, 672f, 734f, 642f)
                quadTo(766f, 612f, 766f, 566f)
                quadTo(750f, 558f, 728f, 553f)
                quadTo(706f, 548f, 685f, 548f)
                quadTo(643f, 548f, 619.5f, 565.5f)
                quadTo(596f, 583f, 596f, 614f)
                quadTo(596f, 640f, 616.5f, 656f)
                quadTo(637f, 672f, 666f, 672f)
                close()
            }
        }.build()
        return _MatchCase!!
    }

@Suppress("ObjectPropertyName")
private var _MatchCase: ImageVector? = null
