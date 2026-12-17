package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.Acorn: ImageVector
    get() {
        if (_Acorn != null) {
            return _Acorn!!
        }
        _Acorn = ImageVector.Builder(
            name = "Acorn",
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
                moveTo(18f, 10f)
                lineToRelative(-0.45f, 4.1f)
                arcToRelative(8.36f, 8.36f, 0f, false, true, -5.18f, 6.83f)
                arcToRelative(1f, 1f, 0f, false, true, -0.74f, 0f)
                arcToRelative(8.36f, 8.36f, 0f, false, true, -5.18f, -6.83f)
                lineToRelative(-0.45f, -4.1f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(13f, 3f)
                arcToRelative(4.9f, 4.9f, 0f, false, false, -1f, 3f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(8f, 6f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-12f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
            }
        }.build()
        return _Acorn!!
    }

@Suppress("ObjectPropertyName")
private var _Acorn: ImageVector? = null
