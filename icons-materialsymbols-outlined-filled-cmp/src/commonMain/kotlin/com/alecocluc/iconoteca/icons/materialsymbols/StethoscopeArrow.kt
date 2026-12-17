package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.StethoscopeArrow: ImageVector
    get() {
        if (_StethoscopeArrow != null) {
            return _StethoscopeArrow!!
        }
        _StethoscopeArrow = ImageVector.Builder(
            name = "StethoscopeArrow",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(720f, 840f)
                lineTo(678f, 798f)
                lineTo(765f, 710f)
                lineTo(560f, 710f)
                lineTo(560f, 650f)
                lineTo(765f, 650f)
                lineTo(678f, 562f)
                lineTo(720f, 520f)
                lineTo(880f, 680f)
                lineTo(720f, 840f)
                close()
                moveTo(540f, 879f)
                quadTo(428f, 879f, 354f, 800.5f)
                quadTo(280f, 722f, 280f, 613f)
                lineTo(280f, 578f)
                quadTo(195f, 567f, 137.5f, 502.5f)
                quadTo(80f, 438f, 80f, 350f)
                lineTo(80f, 120f)
                lineTo(200f, 120f)
                lineTo(200f, 80f)
                lineTo(260f, 80f)
                lineTo(260f, 220f)
                lineTo(200f, 220f)
                lineTo(200f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 350f)
                quadTo(140f, 421f, 189.5f, 470.5f)
                quadTo(239f, 520f, 310f, 520f)
                quadTo(381f, 520f, 430.5f, 470.5f)
                quadTo(480f, 421f, 480f, 350f)
                lineTo(480f, 180f)
                lineTo(420f, 180f)
                lineTo(420f, 220f)
                lineTo(360f, 220f)
                lineTo(360f, 80f)
                lineTo(420f, 80f)
                lineTo(420f, 120f)
                lineTo(540f, 120f)
                lineTo(540f, 350f)
                quadTo(540f, 438f, 482.5f, 502.5f)
                quadTo(425f, 567f, 340f, 578f)
                lineTo(340f, 613f)
                quadTo(340f, 698f, 396.5f, 758.5f)
                quadTo(453f, 819f, 540f, 819f)
                lineTo(540f, 879f)
                close()
            }
        }.build()
        return _StethoscopeArrow!!
    }

@Suppress("ObjectPropertyName")
private var _StethoscopeArrow: ImageVector? = null
