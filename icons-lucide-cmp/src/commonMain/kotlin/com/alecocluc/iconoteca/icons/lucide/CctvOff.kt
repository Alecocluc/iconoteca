package com.alecocluc.iconoteca.icons.lucide

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Lucide.CctvOff: ImageVector
    get() {
        if (_CctvOff != null) {
            return _CctvOff!!
        }
        _CctvOff = ImageVector.Builder(
            name = "CctvOff",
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
                moveToRelative(12.309f, 6.652f)
                lineToRelative(4.797f, 2.401f)
                arcToRelative(1f, 1f, 0f, false, true, 0.447f, 1.341f)
                lineToRelative(-0.501f, 1.001f)
                lineToRelative(0.605f, 0.605f)
                horizontalLineToRelative(2.725f)
                arcToRelative(1f, 1f, 0f, false, true, 0.894f, 1.447f)
                lineToRelative(-0.724f, 1.448f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveToRelative(15.166f, 15.166f)
                lineToRelative(-0.719f, 1.439f)
                arcToRelative(1f, 1f, 0f, false, true, -1.342f, 0.447f)
                lineTo(3.61f, 12.3f)
                arcToRelative(2.92f, 2.92f, 0f, false, true, -1.3f, -3.91f)
                lineTo(3.69f, 5.6f)
                arcToRelative(2.9f, 2.9f, 0f, false, true, 0.873f, -1.037f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(2f, 19f)
                horizontalLineToRelative(3.76f)
                arcToRelative(2f, 2f, 0f, false, false, 1.8f, -1.1f)
                lineToRelative(1.441f, -2.902f)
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
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(2f, 21f)
                verticalLineToRelative(-4f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(7f, 9f)
                horizontalLineToRelative(0.01f)
            }
        }.build()
        return _CctvOff!!
    }

@Suppress("ObjectPropertyName")
private var _CctvOff: ImageVector? = null
