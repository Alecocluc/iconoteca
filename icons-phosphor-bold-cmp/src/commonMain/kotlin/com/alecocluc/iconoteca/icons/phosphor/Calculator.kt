package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Calculator: ImageVector
    get() {
        if (_Calculator != null) {
            return _Calculator!!
        }
        _Calculator = ImageVector.Builder(
            name = "Calculator",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 20f)
                horizontalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 36f, 40f)
                verticalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 200f, 20f)
                close()
                moveToRelative(-4f, 192f)
                horizontalLineTo(60f)
                verticalLineTo(44f)
                horizontalLineTo(196f)
                close()
                moveTo(80f, 76f)
                arcTo(12f, 12f, 0f, false, true, 92f, 64f)
                horizontalLineToRelative(72f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(92f)
                arcTo(12f, 12f, 0f, false, true, 80f, 76f)
                close()
                moveToRelative(40f, 52f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 120f, 128f)
                close()
                moveToRelative(48f, 0f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 168f, 128f)
                close()
                moveToRelative(-48f, 48f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 120f, 176f)
                close()
                moveToRelative(48f, 0f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 168f, 176f)
                close()
            }
        }.build()
        return _Calculator!!
    }

@Suppress("ObjectPropertyName")
private var _Calculator: ImageVector? = null
