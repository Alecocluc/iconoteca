package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.VotingChip: ImageVector
    get() {
        if (_VotingChip != null) {
            return _VotingChip!!
        }
        _VotingChip = ImageVector.Builder(
            name = "VotingChip",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 760f)
                quadTo(203f, 760f, 121.5f, 678.5f)
                quadTo(40f, 597f, 40f, 480f)
                quadTo(40f, 363f, 121.5f, 281.5f)
                quadTo(203f, 200f, 320f, 200f)
                lineTo(640f, 200f)
                quadTo(757f, 200f, 838.5f, 281.5f)
                quadTo(920f, 363f, 920f, 480f)
                quadTo(920f, 597f, 838.5f, 678.5f)
                quadTo(757f, 760f, 640f, 760f)
                lineTo(320f, 760f)
                close()
                moveTo(340f, 590f)
                lineTo(380f, 590f)
                lineTo(380f, 500f)
                lineTo(470f, 500f)
                lineTo(470f, 460f)
                lineTo(380f, 460f)
                lineTo(380f, 370f)
                lineTo(340f, 370f)
                lineTo(340f, 460f)
                lineTo(250f, 460f)
                lineTo(250f, 500f)
                lineTo(340f, 500f)
                lineTo(340f, 590f)
                close()
                moveTo(630f, 590f)
                lineTo(670f, 590f)
                lineTo(670f, 370f)
                lineTo(570f, 370f)
                lineTo(570f, 410f)
                lineTo(630f, 410f)
                lineTo(630f, 590f)
                close()
            }
        }.build()
        return _VotingChip!!
    }

@Suppress("ObjectPropertyName")
private var _VotingChip: ImageVector? = null
