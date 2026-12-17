package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.VotingChip: ImageVector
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
                quadTo(731.3f, 700f, 795.65f, 635.71f)
                quadTo(860f, 571.42f, 860f, 480.21f)
                quadTo(860f, 389f, 795.65f, 324.5f)
                quadTo(731.3f, 260f, 640f, 260f)
                lineTo(320f, 260f)
                quadTo(228.7f, 260f, 164.35f, 324.29f)
                quadTo(100f, 388.58f, 100f, 479.79f)
                quadTo(100f, 571f, 164.35f, 635.5f)
                quadTo(228.7f, 700f, 320f, 700f)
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
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _VotingChip!!
    }

@Suppress("ObjectPropertyName")
private var _VotingChip: ImageVector? = null
