package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.StepOver: ImageVector
    get() {
        if (_StepOver != null) {
            return _StepOver!!
        }
        _StepOver = ImageVector.Builder(
            name = "StepOver",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(402f, 727.88f)
                quadTo(370f, 695.76f, 370f, 649.88f)
                quadTo(370f, 604f, 402.12f, 572f)
                quadTo(434.24f, 540f, 480.12f, 540f)
                quadTo(526f, 540f, 558f, 572.12f)
                quadTo(590f, 604.24f, 590f, 650.12f)
                quadTo(590f, 696f, 557.88f, 728f)
                quadTo(525.76f, 760f, 479.88f, 760f)
                quadTo(434f, 760f, 402f, 727.88f)
                close()
                moveTo(165f, 470f)
                quadTo(183f, 353f, 272f, 276.5f)
                quadTo(361f, 200f, 479f, 200f)
                quadTo(560f, 200f, 628f, 237f)
                quadTo(696f, 274f, 740f, 336f)
                lineTo(740f, 200f)
                lineTo(800f, 200f)
                lineTo(800f, 470f)
                lineTo(530f, 470f)
                lineTo(530f, 410f)
                lineTo(716f, 410f)
                quadTo(684f, 343f, 620.83f, 301.5f)
                quadTo(557.66f, 260f, 480f, 260f)
                quadTo(386.45f, 260f, 315.23f, 319.5f)
                quadTo(244f, 379f, 226f, 470f)
                lineTo(165f, 470f)
                close()
            }
        }.build()
        return _StepOver!!
    }

@Suppress("ObjectPropertyName")
private var _StepOver: ImageVector? = null
