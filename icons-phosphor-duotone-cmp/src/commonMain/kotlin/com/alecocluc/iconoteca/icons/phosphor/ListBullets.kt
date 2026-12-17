package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ListBullets: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 64f)
                verticalLineTo(192f)
                horizontalLineTo(44f)
                verticalLineTo(64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 64f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(88f)
                arcTo(8f, 8f, 0f, false, true, 80f, 64f)
                close()
                moveToRelative(136f, 56f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(0f, 64f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(44f, 52f)
                arcTo(12f, 12f, 0f, true, false, 56f, 64f)
                arcTo(12f, 12f, 0f, false, false, 44f, 52f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 44f, 116f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 44f, 180f)
                close()
            }
        }.build()
        return _ListBullets!!
    }

@Suppress("ObjectPropertyName")
private var _ListBullets: ImageVector? = null
