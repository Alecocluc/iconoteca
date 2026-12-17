package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Scroll: ImageVector
    get() {
        if (_Scroll != null) {
            return _Scroll!!
        }
        _Scroll = ImageVector.Builder(
            name = "Scroll",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(100f, 104f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(104f)
                arcTo(4f, 4f, 0f, false, true, 100f, 104f)
                close()
                moveToRelative(4f, 36f)
                horizontalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
                moveToRelative(124f, 52f)
                arcToRelative(28f, 28f, 0f, false, true, -28f, 28f)
                horizontalLineTo(88f)
                arcToRelative(28f, 28f, 0f, false, true, -28f, -28f)
                verticalLineTo(64f)
                arcToRelative(20f, 20f, 0f, false, false, -40f, 0f)
                curveToRelative(0f, 7.78f, 6.34f, 12.75f, 6.4f, 12.8f)
                arcToRelative(4f, 4f, 0f, true, true, -4.8f, 6.4f)
                curveTo(21.21f, 82.91f, 12f, 75.86f, 12f, 64f)
                arcTo(28f, 28f, 0f, false, true, 40f, 36f)
                horizontalLineTo(176f)
                arcToRelative(28f, 28f, 0f, false, true, 28f, 28f)
                verticalLineTo(172f)
                horizontalLineToRelative(12f)
                arcToRelative(4f, 4f, 0f, false, true, 2.4f, 0.8f)
                curveTo(218.79f, 173.09f, 228f, 180.14f, 228f, 192f)
                close()
                moveToRelative(-120f, 0f)
                curveToRelative(0f, -7.78f, -6.34f, -12.75f, -6.4f, -12.8f)
                arcTo(4f, 4f, 0f, false, true, 104f, 172f)
                horizontalLineToRelative(92f)
                verticalLineTo(64f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(59.57f)
                arcTo(27.9f, 27.9f, 0f, false, true, 68f, 64f)
                verticalLineTo(192f)
                arcToRelative(20f, 20f, 0f, false, false, 40f, 0f)
                close()
                moveToRelative(112f, 0f)
                curveToRelative(0f, -6f, -3.74f, -10.3f, -5.5f, -12f)
                horizontalLineTo(112.61f)
                arcTo(23.31f, 23.31f, 0f, false, true, 116f, 192f)
                arcToRelative(27.94f, 27.94f, 0f, false, true, -8.42f, 20f)
                horizontalLineTo(200f)
                arcTo(20f, 20f, 0f, false, false, 220f, 192f)
                close()
            }
        }.build()
        return _Scroll!!
    }

@Suppress("ObjectPropertyName")
private var _Scroll: ImageVector? = null
