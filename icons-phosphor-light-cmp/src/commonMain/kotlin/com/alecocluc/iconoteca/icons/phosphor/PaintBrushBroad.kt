package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PaintBrushBroad: ImageVector
    get() {
        if (_PaintBrushBroad != null) {
            return _PaintBrushBroad!!
        }
        _PaintBrushBroad = ImageVector.Builder(
            name = "PaintBrushBroad",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 26f)
                horizontalLineTo(72f)
                arcTo(38f, 38f, 0f, false, false, 34f, 64f)
                verticalLineToRelative(72f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, 22f)
                horizontalLineToRelative(48f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2.23f)
                lineTo(98.08f, 207f)
                arcToRelative(6.74f, 6.74f, 0f, false, false, -0.08f, 1f)
                arcToRelative(30f, 30f, 0f, false, false, 60f, 0f)
                arcToRelative(6.74f, 6.74f, 0f, false, false, -0.08f, -1f)
                lineTo(150f, 160.23f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2.23f)
                horizontalLineToRelative(48f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, -22f)
                verticalLineTo(32f)
                arcTo(6f, 6f, 0f, false, false, 216f, 26f)
                close()
                moveTo(72f, 38f)
                horizontalLineTo(178f)
                verticalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(38f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(68f)
                horizontalLineTo(46f)
                verticalLineTo(64f)
                arcTo(26f, 26f, 0f, false, true, 72f, 38f)
                close()
                moveTo(200f, 146f)
                horizontalLineTo(152f)
                arcToRelative(14f, 14f, 0f, false, false, -13.86f, 16f)
                lineToRelative(0f, 0.15f)
                lineTo(146f, 208.47f)
                arcToRelative(18f, 18f, 0f, false, true, -36f, 0f)
                lineToRelative(7.82f, -46.34f)
                lineToRelative(0f, -0.15f)
                arcTo(14f, 14f, 0f, false, false, 104f, 146f)
                horizontalLineTo(56f)
                arcToRelative(10f, 10f, 0f, false, true, -10f, -10f)
                verticalLineTo(118f)
                horizontalLineTo(210f)
                verticalLineToRelative(18f)
                arcTo(10f, 10f, 0f, false, true, 200f, 146f)
                close()
            }
        }.build()
        return _PaintBrushBroad!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBrushBroad: ImageVector? = null
