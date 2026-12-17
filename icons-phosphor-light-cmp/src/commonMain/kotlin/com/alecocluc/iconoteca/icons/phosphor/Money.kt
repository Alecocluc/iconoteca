package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Money: ImageVector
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
                moveTo(128f, 166f)
                arcToRelative(38f, 38f, 0f, true, false, -38f, -38f)
                arcTo(38f, 38f, 0f, false, false, 128f, 166f)
                close()
                moveToRelative(0f, -64f)
                arcToRelative(26f, 26f, 0f, true, true, -26f, 26f)
                arcTo(26f, 26f, 0f, false, true, 128f, 102f)
                close()
                moveTo(240f, 58f)
                horizontalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineTo(240f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(64f)
                arcTo(6f, 6f, 0f, false, false, 240f, 58f)
                close()
                moveTo(22f, 108.82f)
                arcTo(54.73f, 54.73f, 0f, false, false, 60.82f, 70f)
                horizontalLineTo(195.18f)
                arcTo(54.73f, 54.73f, 0f, false, false, 234f, 108.82f)
                verticalLineToRelative(38.36f)
                arcTo(54.73f, 54.73f, 0f, false, false, 195.18f, 186f)
                horizontalLineTo(60.82f)
                arcTo(54.73f, 54.73f, 0f, false, false, 22f, 147.18f)
                close()
                moveTo(234f, 96.29f)
                arcTo(42.8f, 42.8f, 0f, false, true, 207.71f, 70f)
                horizontalLineTo(234f)
                close()
                moveTo(48.29f, 70f)
                arcTo(42.8f, 42.8f, 0f, false, true, 22f, 96.29f)
                verticalLineTo(70f)
                close()
                moveTo(22f, 159.71f)
                arcTo(42.8f, 42.8f, 0f, false, true, 48.29f, 186f)
                horizontalLineTo(22f)
                close()
                moveTo(207.71f, 186f)
                arcTo(42.8f, 42.8f, 0f, false, true, 234f, 159.71f)
                verticalLineTo(186f)
                close()
            }
        }.build()
        return _Money!!
    }

@Suppress("ObjectPropertyName")
private var _Money: ImageVector? = null
