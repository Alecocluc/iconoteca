package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.Sparkle: ImageVector
    get() {
        if (_Sparkle != null) {
            return _Sparkle!!
        }
        _Sparkle = ImageVector.Builder(
            name = "Sparkle",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(21f, 12f)
                curveToRelative(-6.597f, 0f, -9f, 2.403f, -9f, 9f)
                curveToRelative(0f, -6.597f, -2.403f, -9f, -9f, -9f)
                curveToRelative(6.597f, 0f, 9f, -2.403f, 9f, -9f)
                curveToRelative(0f, 6.597f, 2.403f, 9f, 9f, 9f)
            }
        }.build()
        return _Sparkle!!
    }

@Suppress("ObjectPropertyName")
private var _Sparkle: ImageVector? = null
