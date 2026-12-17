package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.Pillow: ImageVector
    get() {
        if (_Pillow != null) {
            return _Pillow!!
        }
        _Pillow = ImageVector.Builder(
            name = "Pillow",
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
                moveTo(6f, 9f)
                arcToRelative(9.34f, 9.34f, 0f, false, true, 0f, 6f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(21.699f, 16.607f)
                curveToRelative(0.481f, 0.934f, 0.28f, 2.088f, -0.486f, 2.79f)
                curveToRelative(-0.767f, 0.703f, -1.9f, 0.77f, -2.74f, 0.165f)
                arcToRelative(48f, 48f, 0f, false, true, -12.946f, 0f)
                arcToRelative(2.16f, 2.16f, 0f, false, true, -2.74f, -0.165f)
                arcToRelative(2.345f, 2.345f, 0f, false, true, -0.486f, -2.79f)
                arcToRelative(41.7f, 41.7f, 0f, false, true, 0f, -9.163f)
                arcToRelative(2.346f, 2.346f, 0f, false, true, 0.433f, -2.856f)
                arcToRelative(2.16f, 2.16f, 0f, false, true, 2.793f, -0.145f)
                arcToRelative(48f, 48f, 0f, false, true, 12.946f, 0f)
                arcToRelative(2.16f, 2.16f, 0f, false, true, 2.793f, 0.145f)
                curveToRelative(0.78f, 0.726f, 0.961f, 1.918f, 0.433f, 2.856f)
                arcToRelative(41.7f, 41.7f, 0f, false, true, 0f, 9.163f)
            }
        }.build()
        return _Pillow!!
    }

@Suppress("ObjectPropertyName")
private var _Pillow: ImageVector? = null
