package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.PaintBrushBroad: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 112f)
                verticalLineToRelative(24f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, -7.92f, 9.13f)
                lineTo(152f, 208f)
                arcToRelative(24f, 24f, 0f, false, true, -48f, 0f)
                lineToRelative(7.92f, -46.87f)
                arcTo(8f, 8f, 0f, false, false, 104f, 152f)
                horizontalLineTo(56f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(112f)
                close()
            }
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
                verticalLineToRelative(64f)
                horizontalLineTo(48f)
                verticalLineTo(64f)
                arcTo(24f, 24f, 0f, false, true, 72f, 40f)
                close()
                moveTo(200f, 144f)
                horizontalLineTo(152f)
                arcToRelative(16f, 16f, 0f, false, false, -15.84f, 18.26f)
                lineToRelative(0f, 0.2f)
                lineTo(144f, 208.6f)
                arcToRelative(16f, 16f, 0f, false, true, -32f, 0f)
                lineToRelative(7.8f, -46.14f)
                lineToRelative(0f, -0.2f)
                arcTo(16f, 16f, 0f, false, false, 104f, 144f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(120f)
                horizontalLineTo(208f)
                verticalLineToRelative(16f)
                arcTo(8f, 8f, 0f, false, true, 200f, 144f)
                close()
            }
        }.build()
        return _PaintBrushBroad!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBrushBroad: ImageVector? = null
