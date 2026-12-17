package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.XMark: ImageVector
    get() {
        if (_XMark != null) {
            return _XMark!!
        }
        _XMark = ImageVector.Builder(
            name = "XMark",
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
                moveTo(12f, 16f)
                lineToRelative(3.644f, 3.644f)
                arcToRelative(1.21f, 1.21f, 0f, false, false, 1.712f, 0f)
                lineToRelative(2.288f, -2.288f)
                arcToRelative(1.21f, 1.21f, 0f, false, false, 0f, -1.712f)
                lineToRelative(-3.644f, -3.644f)
                lineToRelative(3.644f, -3.644f)
                arcToRelative(1.21f, 1.21f, 0f, false, false, 0f, -1.712f)
                lineToRelative(-2.288f, -2.288f)
                arcToRelative(1.21f, 1.21f, 0f, false, false, -1.712f, 0f)
                lineToRelative(-3.644f, 3.644f)
                lineToRelative(-3.644f, -3.644f)
                arcToRelative(1.21f, 1.21f, 0f, false, false, -1.712f, 0f)
                lineToRelative(-2.288f, 2.288f)
                arcToRelative(1.21f, 1.21f, 0f, false, false, 0f, 1.712f)
                lineToRelative(3.644f, 3.644f)
                lineToRelative(-3.644f, 3.644f)
                arcToRelative(1.21f, 1.21f, 0f, false, false, 0f, 1.712f)
                lineToRelative(2.288f, 2.288f)
                arcToRelative(1.21f, 1.21f, 0f, false, false, 1.712f, 0f)
                lineToRelative(3.644f, -3.644f)
            }
        }.build()
        return _XMark!!
    }

@Suppress("ObjectPropertyName")
private var _XMark: ImageVector? = null
