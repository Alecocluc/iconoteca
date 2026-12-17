package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.HandFist: ImageVector
    get() {
        if (_HandFist != null) {
            return _HandFist!!
        }
        _HandFist = ImageVector.Builder(
            name = "HandFist",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 76f)
                horizontalLineTo(188f)
                verticalLineTo(64f)
                arcToRelative(36f, 36f, 0f, false, false, -60f, -26.8f)
                arcTo(36f, 36f, 0f, false, false, 69.27f, 54.54f)
                arcTo(36f, 36f, 0f, false, false, 20f, 88f)
                verticalLineToRelative(40f)
                arcToRelative(108f, 108f, 0f, false, false, 216f, 0f)
                verticalLineTo(112f)
                arcTo(36f, 36f, 0f, false, false, 200f, 76f)
                close()
                moveTo(140f, 64f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineTo(76f)
                horizontalLineTo(140f)
                close()
                moveTo(92f, 64f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
                moveTo(44f, 88f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(16f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
                moveToRelative(168f, 40f)
                arcTo(84f, 84f, 0f, false, true, 44.61f, 138.15f)
                arcTo(35.93f, 35.93f, 0f, false, false, 80f, 130.8f)
                arcToRelative(35.89f, 35.89f, 0f, false, false, 43.65f, 3.34f)
                arcTo(36.23f, 36.23f, 0f, false, false, 130f, 140.5f)
                arcTo(51.82f, 51.82f, 0f, false, false, 116f, 176f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                arcToRelative(28f, 28f, 0f, false, true, 28f, -28f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(100f)
                horizontalLineToRelative(60f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                close()
            }
        }.build()
        return _HandFist!!
    }

@Suppress("ObjectPropertyName")
private var _HandFist: ImageVector? = null
