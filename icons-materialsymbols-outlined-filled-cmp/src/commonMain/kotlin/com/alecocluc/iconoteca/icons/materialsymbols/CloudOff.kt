package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CloudOff: ImageVector
    get() {
        if (_CloudOff != null) {
            return _CloudOff!!
        }
        _CloudOff = ImageVector.Builder(
            name = "CloudOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(818f, 904f)
                lineTo(703f, 789f)
                lineTo(248f, 789f)
                quadTo(160f, 789f, 100f, 730f)
                quadTo(40f, 671f, 40f, 583f)
                quadTo(40f, 503f, 90.5f, 449f)
                quadTo(141f, 395f, 217f, 383f)
                quadTo(219f, 369f, 223.5f, 351.5f)
                quadTo(228f, 334f, 236f, 320f)
                lineTo(70f, 154f)
                lineTo(112f, 112f)
                lineTo(861f, 861f)
                lineTo(818f, 904f)
                close()
                moveTo(854f, 758f)
                lineTo(316f, 227f)
                quadTo(352f, 198f, 393.5f, 184.5f)
                quadTo(435f, 171f, 478f, 171f)
                quadTo(589f, 171f, 668.5f, 250f)
                quadTo(748f, 329f, 748f, 440f)
                lineTo(748f, 461f)
                quadTo(820f, 460f, 870f, 506f)
                quadTo(920f, 552f, 920f, 623f)
                quadTo(920f, 658f, 903.5f, 696.5f)
                quadTo(887f, 735f, 854f, 758f)
                close()
            }
        }.build()
        return _CloudOff!!
    }

@Suppress("ObjectPropertyName")
private var _CloudOff: ImageVector? = null
