package com.alecocluc.iconoteca.icons.lucide

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Lucide.HeartX: ImageVector
    get() {
        if (_HeartX != null) {
            return _HeartX!!
        }
        _HeartX = ImageVector.Builder(
            name = "HeartX",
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
                moveToRelative(15.5f, 12.5f)
                lineToRelative(5f, 5f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveToRelative(20.5f, 12.5f)
                lineToRelative(-5f, 5f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(21.955f, 8.774f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -9.546f, -2.95f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, -0.818f, 0f)
                arcTo(5.5f, 5.5f, 0f, false, false, 2f, 9.5f)
                curveToRelative(0f, 2.3f, 1.5f, 4f, 3f, 5.5f)
                lineToRelative(5.508f, 5.332f)
                arcToRelative(2f, 2f, 0f, false, false, 2.57f, 0.352f)
            }
        }.build()
        return _HeartX!!
    }

@Suppress("ObjectPropertyName")
private var _HeartX: ImageVector? = null
