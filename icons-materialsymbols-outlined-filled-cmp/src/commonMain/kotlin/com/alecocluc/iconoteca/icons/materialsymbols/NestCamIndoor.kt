package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.NestCamIndoor: ImageVector
    get() {
        if (_NestCamIndoor != null) {
            return _NestCamIndoor!!
        }
        _NestCamIndoor = ImageVector.Builder(
            name = "NestCamIndoor",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(409f, 431f)
                quadTo(380f, 402f, 380f, 360f)
                quadTo(380f, 318f, 409f, 289f)
                quadTo(438f, 260f, 480f, 260f)
                quadTo(522f, 260f, 551f, 289f)
                quadTo(580f, 318f, 580f, 360f)
                quadTo(580f, 402f, 551f, 431f)
                quadTo(522f, 460f, 480f, 460f)
                quadTo(438f, 460f, 409f, 431f)
                close()
                moveTo(280f, 880f)
                quadTo(280f, 855f, 297.5f, 837.5f)
                quadTo(315f, 820f, 340f, 820f)
                lineTo(450f, 820f)
                quadTo(450f, 751f, 417f, 691.5f)
                quadTo(384f, 632f, 326f, 594f)
                quadTo(266f, 555f, 233f, 493f)
                quadTo(200f, 431f, 200f, 360f)
                quadTo(200f, 243f, 281.5f, 161.5f)
                quadTo(363f, 80f, 480f, 80f)
                quadTo(597f, 80f, 678.5f, 161.5f)
                quadTo(760f, 243f, 760f, 360f)
                quadTo(760f, 432f, 726f, 494f)
                quadTo(692f, 556f, 632f, 595f)
                quadTo(575f, 632f, 542.5f, 691.5f)
                quadTo(510f, 751f, 510f, 820f)
                lineTo(620f, 820f)
                quadTo(645f, 820f, 662.5f, 837.5f)
                quadTo(680f, 855f, 680f, 880f)
                lineTo(280f, 880f)
                close()
                moveTo(636f, 516f)
                quadTo(700f, 452f, 700f, 360f)
                quadTo(700f, 268f, 636f, 204f)
                quadTo(572f, 140f, 480f, 140f)
                quadTo(388f, 140f, 324f, 204f)
                quadTo(260f, 268f, 260f, 360f)
                quadTo(260f, 452f, 324f, 516f)
                quadTo(388f, 580f, 480f, 580f)
                quadTo(572f, 580f, 636f, 516f)
                close()
            }
        }.build()
        return _NestCamIndoor!!
    }

@Suppress("ObjectPropertyName")
private var _NestCamIndoor: ImageVector? = null
