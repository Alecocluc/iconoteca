package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Money: ImageVector
    get() {
        if (_Money != null) {
            return _Money!!
        }
        _Money = ImageVector.Builder(
            name = "Money",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 52f)
                horizontalLineTo(16f)
                arcTo(12f, 12f, 0f, false, false, 4f, 64f)
                verticalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(240f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(64f)
                arcTo(12f, 12f, 0f, false, false, 240f, 52f)
                close()
                moveTo(181.21f, 180f)
                horizontalLineTo(74.79f)
                arcTo(60.18f, 60.18f, 0f, false, false, 28f, 133.21f)
                verticalLineTo(122.79f)
                arcTo(60.18f, 60.18f, 0f, false, false, 74.79f, 76f)
                horizontalLineTo(181.21f)
                arcTo(60.18f, 60.18f, 0f, false, false, 228f, 122.79f)
                verticalLineToRelative(10.42f)
                arcTo(60.18f, 60.18f, 0f, false, false, 181.21f, 180f)
                close()
                moveTo(228f, 97.94f)
                arcTo(36.23f, 36.23f, 0f, false, true, 206.06f, 76f)
                horizontalLineTo(228f)
                close()
                moveTo(49.94f, 76f)
                arcTo(36.23f, 36.23f, 0f, false, true, 28f, 97.94f)
                verticalLineTo(76f)
                close()
                moveTo(28f, 158.06f)
                arcTo(36.23f, 36.23f, 0f, false, true, 49.94f, 180f)
                horizontalLineTo(28f)
                close()
                moveTo(206.06f, 180f)
                arcTo(36.23f, 36.23f, 0f, false, true, 228f, 158.06f)
                verticalLineTo(180f)
                close()
                moveTo(128f, 88f)
                arcToRelative(40f, 40f, 0f, true, false, 40f, 40f)
                arcTo(40f, 40f, 0f, false, false, 128f, 88f)
                close()
                moveToRelative(0f, 56f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 128f, 144f)
                close()
            }
        }.build()
        return _Money!!
    }

@Suppress("ObjectPropertyName")
private var _Money: ImageVector? = null
