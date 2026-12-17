package com.alecocluc.iconoteca.icons.heroicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Heroicons.Outline.ArrowUturnRight: ImageVector
    get() {
        if (_ArrowUturnRight != null) {
            return _ArrowUturnRight!!
        }
        _ArrowUturnRight = ImageVector.Builder(
            name = "ArrowUturnRight",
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
                moveToRelative(15f, 15f)
                lineToRelative(6f, -6f)
                moveToRelative(0f, 0f)
                lineToRelative(-6f, -6f)
                moveToRelative(6f, 6f)
                horizontalLineTo(9f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(3f)
            }
        }.build()
        return _ArrowUturnRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUturnRight: ImageVector? = null
