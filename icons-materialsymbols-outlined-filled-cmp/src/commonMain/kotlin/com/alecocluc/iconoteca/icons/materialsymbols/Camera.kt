package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Camera: ImageVector
    get() {
        if (_Camera != null) {
            return _Camera!!
        }
        _Camera = ImageVector.Builder(
            name = "Camera",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(445f, 338f)
                lineTo(585f, 94f)
                quadTo(675f, 117f, 747.5f, 183f)
                quadTo(820f, 249f, 854f, 338f)
                lineTo(445f, 338f)
                close()
                moveTo(340f, 440f)
                lineTo(200f, 196f)
                quadTo(257f, 140f, 328.5f, 110f)
                quadTo(400f, 80f, 477f, 80f)
                quadTo(494f, 80f, 513.5f, 81.5f)
                quadTo(533f, 83f, 544f, 85f)
                lineTo(340f, 440f)
                close()
                moveTo(93f, 581f)
                quadTo(86f, 557f, 83f, 532f)
                quadTo(80f, 507f, 80f, 482f)
                quadTo(80f, 410f, 103.5f, 345f)
                quadTo(127f, 280f, 172f, 226f)
                lineTo(375f, 581f)
                lineTo(93f, 581f)
                close()
                moveTo(373f, 865f)
                quadTo(283f, 840f, 212f, 774.5f)
                quadTo(141f, 709f, 106f, 621f)
                lineTo(514f, 621f)
                lineTo(373f, 865f)
                close()
                moveTo(488f, 880f)
                quadTo(468f, 880f, 447.5f, 878f)
                quadTo(427f, 876f, 414f, 874f)
                lineTo(619f, 521f)
                lineTo(760f, 765f)
                quadTo(703f, 821f, 632f, 850.5f)
                quadTo(561f, 880f, 488f, 880f)
                close()
                moveTo(789f, 733f)
                lineTo(583f, 378f)
                lineTo(867f, 378f)
                quadTo(874f, 404f, 877f, 430f)
                quadTo(880f, 456f, 880f, 480f)
                quadTo(880f, 549f, 856.5f, 614f)
                quadTo(833f, 679f, 789f, 733f)
                close()
            }
        }.build()
        return _Camera!!
    }

@Suppress("ObjectPropertyName")
private var _Camera: ImageVector? = null
