package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PaintBrushBroad: ImageVector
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
                moveTo(216f, 28f)
                horizontalLineTo(72f)
                arcTo(36f, 36f, 0f, false, false, 36f, 64f)
                verticalLineToRelative(72f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4.52f)
                lineToRelative(-7.9f, 46.81f)
                arcToRelative(3.79f, 3.79f, 0f, false, false, -0.06f, 0.67f)
                arcToRelative(28f, 28f, 0f, false, false, 56f, 0f)
                arcToRelative(3.79f, 3.79f, 0f, false, false, -0.06f, -0.67f)
                lineTo(148f, 160.52f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4.52f)
                horizontalLineToRelative(48f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(32f)
                arcTo(4f, 4f, 0f, false, false, 216f, 28f)
                close()
                moveTo(72f, 36f)
                horizontalLineTo(180f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(36f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(72f)
                horizontalLineTo(44f)
                verticalLineTo(64f)
                arcTo(28f, 28f, 0f, false, true, 72f, 36f)
                close()
                moveTo(200f, 148f)
                horizontalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, false, -11.88f, 13.7f)
                reflectiveCurveToRelative(0f, 0.06f, 0f, 0.1f)
                lineTo(148f, 208.32f)
                arcToRelative(20f, 20f, 0f, false, true, -40f, 0f)
                lineToRelative(7.86f, -46.52f)
                reflectiveCurveToRelative(0f, -0.07f, 0f, -0.1f)
                arcTo(12f, 12f, 0f, false, false, 104f, 148f)
                horizontalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(116f)
                horizontalLineTo(212f)
                verticalLineToRelative(20f)
                arcTo(12f, 12f, 0f, false, true, 200f, 148f)
                close()
            }
        }.build()
        return _PaintBrushBroad!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBrushBroad: ImageVector? = null
