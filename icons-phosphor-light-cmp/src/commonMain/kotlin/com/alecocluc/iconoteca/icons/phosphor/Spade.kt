package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Spade: ImageVector
    get() {
        if (_Spade != null) {
            return _Spade!!
        }
        _Spade = ImageVector.Builder(
            name = "Spade",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(179.84f, 51.39f)
                arcToRelative(284.14f, 284.14f, 0f, false, false, -49.16f, -32.76f)
                arcToRelative(6f, 6f, 0f, false, false, -5.36f, 0f)
                arcTo(284.14f, 284.14f, 0f, false, false, 76.16f, 51.39f)
                curveTo(42.88f, 79.13f, 26f, 107.59f, 26f, 136f)
                arcToRelative(54f, 54f, 0f, false, false, 75.24f, 49.65f)
                lineToRelative(-11f, 36.63f)
                arcTo(6f, 6f, 0f, false, false, 96f, 230f)
                horizontalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, false, 5.75f, -7.72f)
                lineToRelative(-11f, -36.63f)
                arcTo(54f, 54f, 0f, false, false, 230f, 136f)
                curveTo(230f, 107.59f, 213.12f, 79.13f, 179.84f, 51.39f)
                close()
                moveTo(176f, 178f)
                arcToRelative(42f, 42f, 0f, false, true, -27.6f, -10.34f)
                arcToRelative(6f, 6f, 0f, false, false, -9.69f, 6.24f)
                lineTo(151.94f, 218f)
                horizontalLineTo(104.06f)
                lineToRelative(13.23f, -44.1f)
                arcToRelative(6f, 6f, 0f, false, false, -9.69f, -6.24f)
                arcTo(42f, 42f, 0f, false, true, 38f, 136f)
                curveToRelative(0f, -53.73f, 74.77f, -97f, 90f, -105.22f)
                curveTo(143.24f, 39f, 218f, 82.2f, 218f, 136f)
                arcTo(42f, 42f, 0f, false, true, 176f, 178f)
                close()
            }
        }.build()
        return _Spade!!
    }

@Suppress("ObjectPropertyName")
private var _Spade: ImageVector? = null
