package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.StackBackward: ImageVector
    get() {
        if (_StackBackward != null) {
            return _StackBackward!!
        }
        _StackBackward = ImageVector.Builder(
            name = "StackBackward",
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
                moveTo(14f, 12f)
                lineToRelative(6f, -3f)
                lineToRelative(-8f, -4f)
                lineToRelative(-8f, 4f)
                lineToRelative(6f, 3f)
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(10f, 12f)
                lineToRelative(-6f, 3f)
                lineToRelative(8f, 4f)
                lineToRelative(8f, -4f)
                lineToRelative(-6f, -3f)
                lineToRelative(-2f, 1f)
                lineToRelative(-2f, -1f)
            }
        }.build()
        return _StackBackward!!
    }

@Suppress("ObjectPropertyName")
private var _StackBackward: ImageVector? = null
