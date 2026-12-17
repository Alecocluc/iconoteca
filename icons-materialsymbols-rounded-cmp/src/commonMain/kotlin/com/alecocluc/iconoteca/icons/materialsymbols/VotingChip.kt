package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.VotingChip: ImageVector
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
                moveTo(320f, 700f)
                lineTo(640f, 700f)
                quadTo(731f, 700f, 795.5f, 635.5f)
                quadTo(860f, 571f, 860f, 480f)
                quadTo(860f, 389f, 795.5f, 324.5f)
                quadTo(731f, 260f, 640f, 260f)
                lineTo(320f, 260f)
                quadTo(229f, 260f, 164.5f, 324.5f)
                quadTo(100f, 389f, 100f, 480f)
                quadTo(100f, 571f, 164.5f, 635.5f)
                quadTo(229f, 700f, 320f, 700f)
                close()
                moveTo(340f, 500f)
                lineTo(340f, 570f)
                quadTo(340f, 578f, 346f, 584f)
                quadTo(352f, 590f, 360f, 590f)
                quadTo(368f, 590f, 374f, 584f)
                quadTo(380f, 578f, 380f, 570f)
                lineTo(380f, 500f)
                lineTo(450f, 500f)
                quadTo(458f, 500f, 464f, 494f)
                quadTo(470f, 488f, 470f, 480f)
                quadTo(470f, 472f, 464f, 466f)
                quadTo(458f, 460f, 450f, 460f)
                lineTo(380f, 460f)
                lineTo(380f, 390f)
                quadTo(380f, 382f, 374f, 376f)
                quadTo(368f, 370f, 360f, 370f)
                quadTo(352f, 370f, 346f, 376f)
                quadTo(340f, 382f, 340f, 390f)
                lineTo(340f, 460f)
                lineTo(270f, 460f)
                quadTo(262f, 460f, 256f, 466f)
                quadTo(250f, 472f, 250f, 480f)
                quadTo(250f, 488f, 256f, 494f)
                quadTo(262f, 500f, 270f, 500f)
                lineTo(340f, 500f)
                close()
                moveTo(630f, 410f)
                lineTo(630f, 570f)
                quadTo(630f, 578f, 636f, 584f)
                quadTo(642f, 590f, 650f, 590f)
                quadTo(658f, 590f, 664f, 584f)
                quadTo(670f, 578f, 670f, 570f)
                lineTo(670f, 400f)
                quadTo(670f, 387f, 661.5f, 378.5f)
                quadTo(653f, 370f, 640f, 370f)
                lineTo(590f, 370f)
                quadTo(582f, 370f, 576f, 376f)
                quadTo(570f, 382f, 570f, 390f)
                quadTo(570f, 398f, 576f, 404f)
                quadTo(582f, 410f, 590f, 410f)
                lineTo(630f, 410f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _VotingChip!!
    }

@Suppress("ObjectPropertyName")
private var _VotingChip: ImageVector? = null
