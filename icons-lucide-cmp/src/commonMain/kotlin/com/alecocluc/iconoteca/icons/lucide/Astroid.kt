package com.alecocluc.iconoteca.icons.lucide

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Lucide.Astroid: ImageVector
    get() {
        if (_Astroid != null) {
            return _Astroid!!
        }
        _Astroid = ImageVector.Builder(
            name = "Astroid",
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
                moveTo(12.983f, 21.186f)
                arcToRelative(1f, 1f, 0f, false, true, -1.966f, 0f)
                arcToRelative(10f, 10f, 0f, false, false, -8.203f, -8.203f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.966f)
                arcToRelative(10f, 10f, 0f, false, false, 8.203f, -8.203f)
                arcToRelative(1f, 1f, 0f, false, true, 1.966f, 0f)
                arcToRelative(10f, 10f, 0f, false, false, 8.203f, 8.203f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.966f)
                arcToRelative(10f, 10f, 0f, false, false, -8.203f, 8.203f)
            }
        }.build()
        return _Astroid!!
    }

@Suppress("ObjectPropertyName")
private var _Astroid: ImageVector? = null
