package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Scroll: ImageVector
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
                moveTo(98f, 136f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(104f)
                arcTo(6f, 6f, 0f, false, true, 98f, 136f)
                close()
                moveToRelative(6f, -26f)
                horizontalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
                moveToRelative(126f, 82f)
                arcToRelative(30f, 30f, 0f, false, true, -30f, 30f)
                horizontalLineTo(88f)
                arcToRelative(30f, 30f, 0f, false, true, -30f, -30f)
                verticalLineTo(64f)
                arcToRelative(18f, 18f, 0f, false, false, -36f, 0f)
                curveToRelative(0f, 6.76f, 5.58f, 11.19f, 5.64f, 11.23f)
                arcTo(6f, 6f, 0f, true, true, 20.4f, 84.8f)
                curveTo(20f, 84.48f, 10f, 76.85f, 10f, 64f)
                arcTo(30f, 30f, 0f, false, true, 40f, 34f)
                horizontalLineTo(176f)
                arcToRelative(30f, 30f, 0f, false, true, 30f, 30f)
                verticalLineTo(170f)
                horizontalLineToRelative(10f)
                arcToRelative(6f, 6f, 0f, false, true, 3.6f, 1.2f)
                curveTo(220f, 171.52f, 230f, 179.15f, 230f, 192f)
                close()
                moveToRelative(-124f, 0f)
                curveToRelative(0f, -6.76f, -5.59f, -11.19f, -5.64f, -11.23f)
                arcTo(6f, 6f, 0f, false, true, 104f, 170f)
                horizontalLineToRelative(90f)
                verticalLineTo(64f)
                arcToRelative(18f, 18f, 0f, false, false, -18f, -18f)
                horizontalLineTo(64f)
                arcToRelative(29.82f, 29.82f, 0f, false, true, 6f, 18f)
                verticalLineTo(192f)
                arcToRelative(18f, 18f, 0f, false, false, 36f, 0f)
                close()
                moveToRelative(112f, 0f)
                arcToRelative(14.94f, 14.94f, 0f, false, false, -4.34f, -10f)
                horizontalLineTo(115.88f)
                arcTo(24.83f, 24.83f, 0f, false, true, 118f, 192f)
                arcToRelative(29.87f, 29.87f, 0f, false, true, -6f, 18f)
                horizontalLineToRelative(88f)
                arcTo(18f, 18f, 0f, false, false, 218f, 192f)
                close()
            }
        }.build()
        return _Scroll!!
    }

@Suppress("ObjectPropertyName")
private var _Scroll: ImageVector? = null
