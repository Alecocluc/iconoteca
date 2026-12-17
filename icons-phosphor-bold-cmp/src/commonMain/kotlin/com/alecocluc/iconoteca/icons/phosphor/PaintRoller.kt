package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PaintRoller: ImageVector
    get() {
        if (_PaintRoller != null) {
            return _PaintRoller!!
        }
        _PaintRoller = ImageVector.Builder(
            name = "PaintRoller",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 84f)
                horizontalLineTo(216f)
                verticalLineTo(64f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(52f)
                arcTo(20f, 20f, 0f, false, false, 32f, 64f)
                verticalLineTo(84f)
                horizontalLineTo(16f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(32f)
                verticalLineToRelative(20f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(196f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(108f)
                horizontalLineToRelative(12f)
                verticalLineTo(151f)
                lineTo(130.5f, 178.8f)
                arcTo(20.09f, 20.09f, 0f, false, false, 116f, 198f)
                verticalLineToRelative(34f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(201.05f)
                lineToRelative(97.5f, -27.85f)
                arcTo(20.09f, 20.09f, 0f, false, false, 252f, 154f)
                verticalLineTo(104f)
                arcTo(20f, 20f, 0f, false, false, 232f, 84f)
                close()
                moveToRelative(-40f, 40f)
                horizontalLineTo(56f)
                verticalLineTo(68f)
                horizontalLineTo(192f)
                close()
            }
        }.build()
        return _PaintRoller!!
    }

@Suppress("ObjectPropertyName")
private var _PaintRoller: ImageVector? = null
