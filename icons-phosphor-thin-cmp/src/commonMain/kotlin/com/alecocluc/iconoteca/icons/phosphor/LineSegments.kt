package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.LineSegments: ImageVector
    get() {
        if (_LineSegments != null) {
            return _LineSegments!!
        }
        _LineSegments = ImageVector.Builder(
            name = "LineSegments",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(235.81f, 36.19f)
                arcToRelative(28f, 28f, 0f, false, false, -39.6f, 0f)
                horizontalLineToRelative(0f)
                arcToRelative(28f, 28f, 0f, false, false, 0f, 39.6f)
                arcToRelative(26.62f, 26.62f, 0f, false, false, 3.14f, 2.71f)
                lineToRelative(-29.73f, 55.21f)
                arcToRelative(28.08f, 28.08f, 0f, false, false, -26.38f, 3.87f)
                lineToRelative(-24.82f, -24.82f)
                arcTo(28f, 28f, 0f, false, false, 76.2f, 76.19f)
                horizontalLineToRelative(0f)
                arcToRelative(28f, 28f, 0f, false, false, 3.14f, 42.31f)
                lineTo(49.6f, 173.72f)
                arcToRelative(28f, 28f, 0f, false, false, -29.41f, 6.49f)
                horizontalLineToRelative(0f)
                arcToRelative(28f, 28f, 0f, true, false, 39.6f, 0f)
                arcToRelative(28.63f, 28.63f, 0f, false, false, -3.14f, -2.71f)
                lineToRelative(29.73f, -55.21f)
                arcToRelative(28f, 28f, 0f, false, false, 26.38f, -3.87f)
                lineToRelative(24.82f, 24.82f)
                arcToRelative(28f, 28f, 0f, true, false, 39.09f, -5.74f)
                lineTo(206.4f, 82.28f)
                arcToRelative(28f, 28f, 0f, false, false, 29.41f, -46.09f)
                close()
                moveToRelative(-181.68f, 178f)
                arcToRelative(20f, 20f, 0f, true, true, 0f, -28.28f)
                arcTo(20f, 20f, 0f, false, true, 54.13f, 214.15f)
                close()
                moveToRelative(27.72f, -104f)
                arcToRelative(20f, 20f, 0f, true, true, 28.29f, 0f)
                horizontalLineToRelative(0f)
                arcTo(20f, 20f, 0f, false, true, 81.85f, 110.14f)
                close()
                moveToRelative(92.3f, 64f)
                arcToRelative(20f, 20f, 0f, true, true, 0f, -28.29f)
                arcTo(20f, 20f, 0f, false, true, 174.15f, 174.15f)
                close()
                moveToRelative(56f, -104f)
                arcToRelative(20f, 20f, 0f, true, true, 0f, -28.29f)
                arcTo(20f, 20f, 0f, false, true, 230.15f, 70.14f)
                close()
            }
        }.build()
        return _LineSegments!!
    }

@Suppress("ObjectPropertyName")
private var _LineSegments: ImageVector? = null
