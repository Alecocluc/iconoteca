package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ListBullets: ImageVector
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
                moveTo(82f, 64f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(88f)
                arcTo(6f, 6f, 0f, false, true, 82f, 64f)
                close()
                moveToRelative(134f, 58f)
                horizontalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(0f, 64f)
                horizontalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(44f, 54f)
                arcTo(10f, 10f, 0f, true, false, 54f, 64f)
                arcTo(10f, 10f, 0f, false, false, 44f, 54f)
                close()
                moveToRelative(0f, 128f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 44f, 182f)
                close()
                moveToRelative(0f, -64f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 44f, 118f)
                close()
            }
        }.build()
        return _ListBullets!!
    }

@Suppress("ObjectPropertyName")
private var _ListBullets: ImageVector? = null
