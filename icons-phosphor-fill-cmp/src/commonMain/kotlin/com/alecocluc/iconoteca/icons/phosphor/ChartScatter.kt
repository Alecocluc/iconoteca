package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ChartScatter: ImageVector
    get() {
        if (_ChartScatter != null) {
            return _ChartScatter!!
        }
        _ChartScatter = ImageVector.Builder(
            name = "ChartScatter",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 40f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 56f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 216f, 40f)
                close()
                moveTo(188f, 72f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 188f, 72f)
                close()
                moveToRelative(0f, 56f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 188f, 128f)
                close()
                moveToRelative(-40f, -16f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 148f, 112f)
                close()
                moveTo(124f, 72f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 124f, 72f)
                close()
                moveToRelative(-24f, 56f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 100f, 128f)
                close()
                moveToRelative(100f, 64f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(176f)
                horizontalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
            }
        }.build()
        return _ChartScatter!!
    }

@Suppress("ObjectPropertyName")
private var _ChartScatter: ImageVector? = null
