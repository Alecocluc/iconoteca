package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MotionMode: ImageVector
    get() {
        if (_MotionMode != null) {
            return _MotionMode!!
        }
        _MotionMode = ImageVector.Builder(
            name = "MotionMode",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 208f)
                lineTo(200f, 752f)
                quadTo(183f, 733.64f, 168f, 713.12f)
                quadTo(153f, 692.6f, 140f, 671f)
                lineTo(140f, 289f)
                quadTo(153f, 267.4f, 168f, 246.88f)
                quadTo(183f, 226.36f, 200f, 208f)
                close()
                moveTo(340f, 116f)
                lineTo(340f, 844f)
                quadTo(319f, 835.6f, 299f, 825.4f)
                quadTo(279f, 815.2f, 260f, 802f)
                lineTo(260f, 158f)
                quadTo(279f, 144.8f, 299f, 134.6f)
                quadTo(319f, 124.4f, 340f, 116f)
                close()
                moveTo(580f, 857f)
                lineTo(580f, 103f)
                quadTo(706f, 136f, 788f, 239.5f)
                quadTo(870f, 343f, 870f, 480f)
                quadTo(870f, 617f, 788f, 720.5f)
                quadTo(706f, 824f, 580f, 857f)
                close()
                moveTo(480f, 870f)
                quadTo(460f, 870f, 440f, 868f)
                quadTo(420f, 866f, 400f, 862f)
                lineTo(400f, 98f)
                quadTo(420f, 94f, 440f, 92f)
                quadTo(460f, 90f, 480f, 90f)
                quadTo(491f, 90f, 500.67f, 90.5f)
                quadTo(510.33f, 91f, 520f, 92f)
                lineTo(520f, 868f)
                quadTo(510.33f, 869f, 500.67f, 869.5f)
                quadTo(491f, 870f, 480f, 870f)
                close()
            }
        }.build()
        return _MotionMode!!
    }

@Suppress("ObjectPropertyName")
private var _MotionMode: ImageVector? = null
