package com.alecocluc.iconoteca.icons.lucide

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Lucide.Rotate3d: ImageVector
    get() {
        if (_Rotate3d != null) {
            return _Rotate3d!!
        }
        _Rotate3d = ImageVector.Builder(
            name = "Rotate3d",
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
                moveToRelative(15.194f, 13.707f)
                lineToRelative(3.814f, 1.86f)
                lineToRelative(-1.86f, 3.814f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(16.47214f, 7.52786f)
                arcTo(5f, 10f, 0f, true, false, 13f, 21.79796f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(21.79796f, 11f)
                arcTo(10f, 5f, 0f, true, false, 19f, 15.57071f)
            }
        }.build()
        return _Rotate3d!!
    }

@Suppress("ObjectPropertyName")
private var _Rotate3d: ImageVector? = null
