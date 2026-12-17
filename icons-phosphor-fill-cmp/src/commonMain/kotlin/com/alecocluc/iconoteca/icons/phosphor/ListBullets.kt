package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ListBullets: ImageVector
    get() {
        if (_ListBullets != null) {
            return _ListBullets!!
        }
        _ListBullets = ImageVector.Builder(
            name = "ListBullets",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(56f, 128f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 56f, 128f)
                close()
                moveTo(40f, 48f)
                arcTo(16f, 16f, 0f, true, false, 56f, 64f)
                arcTo(16f, 16f, 0f, false, false, 40f, 48f)
                close()
                moveToRelative(0f, 128f)
                arcToRelative(16f, 16f, 0f, true, false, 16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 40f, 176f)
                close()
                moveToRelative(176f, -64f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(120f)
                arcTo(8f, 8f, 0f, false, false, 216f, 112f)
                close()
                moveToRelative(0f, -64f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(56f)
                arcTo(8f, 8f, 0f, false, false, 216f, 48f)
                close()
                moveToRelative(0f, 128f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(184f)
                arcTo(8f, 8f, 0f, false, false, 216f, 176f)
                close()
            }
        }.build()
        return _ListBullets!!
    }

@Suppress("ObjectPropertyName")
private var _ListBullets: ImageVector? = null
