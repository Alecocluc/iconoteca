package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.CircleCaretLeft: ImageVector
    get() {
        if (_CircleCaretLeft != null) {
            return _CircleCaretLeft!!
        }
        _CircleCaretLeft = ImageVector.Builder(
            name = "CircleCaretLeft",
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
                moveTo(9f, 12f)
                lineToRelative(4f, -4f)
                verticalLineToRelative(8f)
                lineToRelative(-4f, -4f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(12f, 21f)
                arcToRelative(9f, 9f, 0f, true, true, 0f, -18f)
                arcToRelative(9f, 9f, 0f, false, true, 0f, 18f)
            }
        }.build()
        return _CircleCaretLeft!!
    }

@Suppress("ObjectPropertyName")
private var _CircleCaretLeft: ImageVector? = null
