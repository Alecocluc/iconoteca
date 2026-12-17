package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PaintBrushBroad: ImageVector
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
                moveTo(216f, 20f)
                horizontalLineTo(72f)
                arcTo(44.05f, 44.05f, 0f, false, false, 28f, 64f)
                verticalLineToRelative(72f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, 28f)
                horizontalLineTo(95.64f)
                lineTo(92f, 207f)
                curveToRelative(0f, 0.33f, 0f, 0.67f, 0f, 1f)
                arcToRelative(36f, 36f, 0f, false, false, 72f, 0f)
                curveToRelative(0f, -0.33f, 0f, -0.67f, 0f, -1f)
                lineToRelative(-3.6f, -43f)
                horizontalLineTo(200f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, -28f)
                verticalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 216f, 20f)
                close()
                moveTo(72f, 44f)
                horizontalLineToRelative(88f)
                verticalLineTo(68f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(44f)
                horizontalLineToRelative(20f)
                verticalLineTo(96f)
                horizontalLineTo(52f)
                verticalLineTo(64f)
                arcTo(20f, 20f, 0f, false, true, 72f, 44f)
                close()
                moveToRelative(128f, 96f)
                horizontalLineTo(156f)
                arcToRelative(20f, 20f, 0f, false, false, -19.85f, 22.4f)
                lineToRelative(3.84f, 46f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                lineToRelative(3.84f, -46f)
                arcTo(20f, 20f, 0f, false, false, 100f, 140f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(120f)
                horizontalLineTo(204f)
                verticalLineToRelative(16f)
                arcTo(4f, 4f, 0f, false, true, 200f, 140f)
                close()
            }
        }.build()
        return _PaintBrushBroad!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBrushBroad: ImageVector? = null
