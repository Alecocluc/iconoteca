package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PuzzlePiece: ImageVector
    get() {
        if (_PuzzlePiece != null) {
            return _PuzzlePiece!!
        }
        _PuzzlePiece = ImageVector.Builder(
            name = "PuzzlePiece",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(222.41f, 155.16f)
                arcToRelative(12f, 12f, 0f, false, false, -11.56f, -0.69f)
                arcTo(16f, 16f, 0f, false, true, 188f, 139f)
                arcTo(16.2f, 16.2f, 0f, false, true, 202.8f, 124f)
                arcToRelative(15.83f, 15.83f, 0f, false, true, 8f, 1.5f)
                arcTo(12f, 12f, 0f, false, false, 228f, 114.7f)
                verticalLineTo(72f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(176f)
                arcToRelative(40.15f, 40.15f, 0f, false, false, -12.62f, -29.16f)
                arcToRelative(39.67f, 39.67f, 0f, false, false, -29.94f, -10.76f)
                arcToRelative(40.08f, 40.08f, 0f, false, false, -37.34f, 37f)
                curveTo(96f, 50.07f, 96f, 51f, 96f, 52f)
                horizontalLineTo(64f)
                arcTo(20f, 20f, 0f, false, false, 44f, 72f)
                verticalLineToRelative(28f)
                arcToRelative(40.15f, 40.15f, 0f, false, false, -29.16f, 12.62f)
                arcTo(40f, 40f, 0f, false, false, 41.1f, 179.9f)
                arcToRelative(28.3f, 28.3f, 0f, false, false, 2.9f, 0.1f)
                verticalLineToRelative(28f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(165.31f)
                arcTo(12f, 12f, 0f, false, false, 222.41f, 155.16f)
                close()
                moveTo(204f, 204f)
                horizontalLineTo(68f)
                verticalLineTo(165.31f)
                arcToRelative(12f, 12f, 0f, false, false, -17.15f, -10.84f)
                arcTo(15.9f, 15.9f, 0f, false, true, 42.8f, 156f)
                arcTo(16.2f, 16.2f, 0f, false, true, 28f, 141.06f)
                arcToRelative(16f, 16f, 0f, false, true, 22.82f, -15.52f)
                arcTo(12f, 12f, 0f, false, false, 68f, 114.7f)
                verticalLineTo(76f)
                horizontalLineToRelative(42.7f)
                arcToRelative(12f, 12f, 0f, false, false, 10.83f, -17.15f)
                arcTo(15.9f, 15.9f, 0f, false, true, 120f, 50.8f)
                arcTo(16.19f, 16.19f, 0f, false, true, 134.94f, 36f)
                arcToRelative(16f, 16f, 0f, false, true, 15.53f, 22.81f)
                arcTo(12f, 12f, 0f, false, false, 161.31f, 76f)
                horizontalLineTo(204f)
                verticalLineToRelative(24f)
                curveToRelative(-1f, 0f, -1.93f, 0f, -2.9f, 0.11f)
                arcTo(40f, 40f, 0f, false, false, 204f, 180f)
                horizontalLineToRelative(0f)
                close()
            }
        }.build()
        return _PuzzlePiece!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzlePiece: ImageVector? = null
