package com.alecocluc.iconoteca.icons.lucide

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Lucide.PlayOff: ImageVector
    get() {
        if (_PlayOff != null) {
            return _PlayOff!!
        }
        _PlayOff = ImageVector.Builder(
            name = "PlayOff",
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
                moveToRelative(10.215f, 4.56f)
                lineToRelative(9.79f, 5.71f)
                arcToRelative(2f, 2f, 0f, false, true, 0.003f, 3.458f)
                lineToRelative(-0.393f, 0.23f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveToRelative(16.042f, 16.042f)
                lineToRelative(-8.034f, 4.686f)
                arcTo(2f, 2f, 0f, false, true, 5f, 19f)
                verticalLineTo(5f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveToRelative(2f, 2f)
                lineToRelative(20f, 20f)
            }
        }.build()
        return _PlayOff!!
    }

@Suppress("ObjectPropertyName")
private var _PlayOff: ImageVector? = null
