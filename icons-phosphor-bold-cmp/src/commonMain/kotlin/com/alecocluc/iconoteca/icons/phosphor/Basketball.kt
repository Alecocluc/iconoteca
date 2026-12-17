package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Basketball: ImageVector
    get() {
        if (_Basketball != null) {
            return _Basketball!!
        }
        _Basketball = ImageVector.Builder(
            name = "Basketball",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveTo(60f, 177.28f)
                arcTo(83.59f, 83.59f, 0f, false, true, 44.87f, 140f)
                horizontalLineTo(75.14f)
                arcTo(83.1f, 83.1f, 0f, false, true, 60f, 177.28f)
                close()
                moveTo(44.87f, 116f)
                arcTo(83.59f, 83.59f, 0f, false, true, 60f, 78.72f)
                arcTo(83.1f, 83.1f, 0f, false, true, 75.14f, 116f)
                close()
                moveTo(116f, 211.13f)
                arcToRelative(83.63f, 83.63f, 0f, false, true, -39f, -16.46f)
                arcTo(106.94f, 106.94f, 0f, false, false, 99.34f, 140f)
                horizontalLineTo(116f)
                close()
                moveTo(116f, 116f)
                horizontalLineTo(99.34f)
                arcTo(106.94f, 106.94f, 0f, false, false, 77f, 61.33f)
                arcToRelative(83.63f, 83.63f, 0f, false, true, 39f, -16.46f)
                close()
                moveToRelative(80f, -37.28f)
                arcTo(83.59f, 83.59f, 0f, false, true, 211.13f, 116f)
                horizontalLineTo(180.86f)
                arcTo(83.1f, 83.1f, 0f, false, true, 196f, 78.72f)
                close()
                moveTo(140f, 211.13f)
                verticalLineTo(140f)
                horizontalLineToRelative(16.66f)
                arcTo(106.94f, 106.94f, 0f, false, false, 179f, 194.67f)
                arcTo(83.63f, 83.63f, 0f, false, true, 140f, 211.13f)
                close()
                moveTo(156.66f, 116f)
                horizontalLineTo(140f)
                verticalLineTo(44.87f)
                arcToRelative(83.63f, 83.63f, 0f, false, true, 39f, 16.46f)
                arcTo(106.94f, 106.94f, 0f, false, false, 156.66f, 116f)
                close()
                moveTo(196f, 177.28f)
                arcTo(83.1f, 83.1f, 0f, false, true, 180.86f, 140f)
                horizontalLineToRelative(30.27f)
                arcTo(83.59f, 83.59f, 0f, false, true, 196f, 177.28f)
                close()
            }
        }.build()
        return _Basketball!!
    }

@Suppress("ObjectPropertyName")
private var _Basketball: ImageVector? = null
