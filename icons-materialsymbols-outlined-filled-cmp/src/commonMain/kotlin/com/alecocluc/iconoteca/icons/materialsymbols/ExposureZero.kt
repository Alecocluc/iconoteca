package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ExposureZero: ImageVector
    get() {
        if (_ExposureZero != null) {
            return _ExposureZero!!
        }
        _ExposureZero = ImageVector.Builder(
            name = "ExposureZero",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 680.5f)
                quadTo(260f, 601f, 260f, 480f)
                quadTo(260f, 359f, 320f, 279.5f)
                quadTo(380f, 200f, 480f, 200f)
                quadTo(580f, 200f, 640f, 279.5f)
                quadTo(700f, 359f, 700f, 480f)
                quadTo(700f, 601f, 640f, 680.5f)
                quadTo(580f, 760f, 480f, 760f)
                quadTo(380f, 760f, 320f, 680.5f)
                close()
                moveTo(594f, 632.5f)
                quadTo(632f, 567f, 632f, 480f)
                quadTo(632f, 393f, 594f, 327.5f)
                quadTo(556f, 262f, 480f, 262f)
                quadTo(404f, 262f, 366f, 327.5f)
                quadTo(328f, 393f, 328f, 480f)
                quadTo(328f, 567f, 366f, 632.5f)
                quadTo(404f, 698f, 480f, 698f)
                quadTo(556f, 698f, 594f, 632.5f)
                close()
            }
        }.build()
        return _ExposureZero!!
    }

@Suppress("ObjectPropertyName")
private var _ExposureZero: ImageVector? = null
