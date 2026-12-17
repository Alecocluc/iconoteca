package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ListBullets: ImageVector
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
                moveTo(76f, 64f)
                arcTo(12f, 12f, 0f, false, true, 88f, 52f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(88f)
                arcTo(12f, 12f, 0f, false, true, 76f, 64f)
                close()
                moveToRelative(140f, 52f)
                horizontalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(0f, 64f)
                horizontalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(44f, 112f)
                arcToRelative(16f, 16f, 0f, true, false, 16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 44f, 112f)
                close()
                moveToRelative(0f, -64f)
                arcTo(16f, 16f, 0f, true, false, 60f, 64f)
                arcTo(16f, 16f, 0f, false, false, 44f, 48f)
                close()
                moveToRelative(0f, 128f)
                arcToRelative(16f, 16f, 0f, true, false, 16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 44f, 176f)
                close()
            }
        }.build()
        return _ListBullets!!
    }

@Suppress("ObjectPropertyName")
private var _ListBullets: ImageVector? = null
