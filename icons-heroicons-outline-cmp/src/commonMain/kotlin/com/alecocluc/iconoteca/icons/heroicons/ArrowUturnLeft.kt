package com.alecocluc.iconoteca.icons.heroicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Heroicons.Outline.ArrowUturnLeft: ImageVector
    get() {
        if (_ArrowUturnLeft != null) {
            return _ArrowUturnLeft!!
        }
        _ArrowUturnLeft = ImageVector.Builder(
            name = "ArrowUturnLeft",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 1.5f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(9f, 15f)
                lineTo(3f, 9f)
                moveToRelative(0f, 0f)
                lineToRelative(6f, -6f)
                moveTo(3f, 9f)
                horizontalLineToRelative(12f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineToRelative(-3f)
            }
        }.build()
        return _ArrowUturnLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUturnLeft: ImageVector? = null
