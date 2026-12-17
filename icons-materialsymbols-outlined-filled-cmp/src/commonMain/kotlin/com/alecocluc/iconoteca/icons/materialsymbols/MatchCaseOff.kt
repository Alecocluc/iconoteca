package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MatchCaseOff: ImageVector
    get() {
        if (_MatchCaseOff != null) {
            return _MatchCaseOff!!
        }
        _MatchCaseOff = ImageVector.Builder(
            name = "MatchCaseOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(150f, 700f)
                lineTo(271f, 369f)
                lineTo(57f, 155f)
                lineTo(100f, 112f)
                lineTo(849f, 861f)
                lineTo(806f, 904f)
                lineTo(482f, 580f)
                lineTo(526f, 700f)
                lineTo(474f, 700f)
                lineTo(431f, 579f)
                lineTo(244f, 579f)
                lineTo(201f, 700f)
                lineTo(150f, 700f)
                close()
                moveTo(306f, 404f)
                lineTo(260f, 535f)
                lineTo(415f, 535f)
                lineTo(403f, 501f)
                lineTo(306f, 404f)
                close()
                moveTo(724f, 651f)
                quadTo(742f, 637f, 754f, 615f)
                quadTo(766f, 593f, 766f, 566f)
                quadTo(750f, 558f, 728f, 553f)
                quadTo(706f, 548f, 685f, 548f)
                quadTo(669f, 548f, 656f, 551f)
                quadTo(643f, 554f, 632f, 559f)
                lineTo(601f, 528f)
                quadTo(617f, 519f, 636f, 514.5f)
                quadTo(655f, 510f, 678f, 510f)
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
                lineTo(773f, 700f)
                lineTo(724f, 651f)
                close()
            }
        }.build()
        return _MatchCaseOff!!
    }

@Suppress("ObjectPropertyName")
private var _MatchCaseOff: ImageVector? = null
