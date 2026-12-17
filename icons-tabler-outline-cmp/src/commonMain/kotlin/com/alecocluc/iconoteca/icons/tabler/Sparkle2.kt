package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.Sparkle2: ImageVector
    get() {
        if (_Sparkle2 != null) {
            return _Sparkle2!!
        }
        _Sparkle2 = ImageVector.Builder(
            name = "Sparkle2",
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
                moveTo(12f, 3f)
                curveToRelative(0.375f, 0f, 0.711f, 0.231f, 0.846f, 0.581f)
                lineToRelative(1.65f, 4.29f)
                arcToRelative(2.85f, 2.85f, 0f, false, false, 1.632f, 1.633f)
                lineToRelative(4.291f, 1.65f)
                arcToRelative(0.906f, 0.906f, 0f, false, true, 0f, 1.692f)
                lineToRelative(-4.29f, 1.65f)
                arcToRelative(2.84f, 2.84f, 0f, false, false, -1.633f, 1.632f)
                lineToRelative(-1.65f, 4.291f)
                arcToRelative(0.906f, 0.906f, 0f, false, true, -1.692f, 0f)
                lineToRelative(-1.65f, -4.29f)
                arcToRelative(2.84f, 2.84f, 0f, false, false, -1.632f, -1.633f)
                lineToRelative(-4.291f, -1.65f)
                arcToRelative(0.906f, 0.906f, 0f, false, true, 0f, -1.692f)
                lineToRelative(4.29f, -1.65f)
                arcToRelative(2.84f, 2.84f, 0f, false, false, 1.633f, -1.632f)
                lineToRelative(1.65f, -4.291f)
                arcToRelative(0.91f, 0.91f, 0f, false, true, 0.846f, -0.581f)
            }
        }.build()
        return _Sparkle2!!
    }

@Suppress("ObjectPropertyName")
private var _Sparkle2: ImageVector? = null
