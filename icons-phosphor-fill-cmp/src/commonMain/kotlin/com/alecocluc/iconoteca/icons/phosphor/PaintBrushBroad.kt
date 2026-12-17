package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.PaintBrushBroad: ImageVector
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
                moveTo(216f, 24f)
                horizontalLineTo(72f)
                arcTo(40f, 40f, 0f, false, false, 32f, 64f)
                verticalLineToRelative(72f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, 24f)
                horizontalLineToRelative(48f)
                lineToRelative(-7.89f, 46.67f)
                arcTo(8.42f, 8.42f, 0f, false, false, 96f, 208f)
                arcToRelative(32f, 32f, 0f, false, false, 64f, 0f)
                arcToRelative(8.42f, 8.42f, 0f, false, false, -0.11f, -1.33f)
                lineTo(152f, 160f)
                horizontalLineToRelative(48f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, -24f)
                verticalLineTo(32f)
                arcTo(8f, 8f, 0f, false, false, 216f, 24f)
                close()
                moveTo(72f, 40f)
                horizontalLineTo(176f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(40f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(72f)
                horizontalLineTo(48f)
                verticalLineTo(64f)
                arcTo(24f, 24f, 0f, false, true, 72f, 40f)
                close()
            }
        }.build()
        return _PaintBrushBroad!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBrushBroad: ImageVector? = null
