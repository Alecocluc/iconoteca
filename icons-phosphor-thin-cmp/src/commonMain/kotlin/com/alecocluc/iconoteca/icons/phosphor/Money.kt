package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Money: ImageVector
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
                moveTo(128f, 164f)
                arcToRelative(36f, 36f, 0f, true, false, -36f, -36f)
                arcTo(36f, 36f, 0f, false, false, 128f, 164f)
                close()
                moveToRelative(0f, -64f)
                arcToRelative(28f, 28f, 0f, true, true, -28f, 28f)
                arcTo(28f, 28f, 0f, false, true, 128f, 100f)
                close()
                moveTo(240f, 60f)
                horizontalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(240f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(64f)
                arcTo(4f, 4f, 0f, false, false, 240f, 60f)
                close()
                moveTo(20f, 107.26f)
                arcTo(52.75f, 52.75f, 0f, false, false, 59.26f, 68f)
                horizontalLineTo(196.74f)
                arcTo(52.75f, 52.75f, 0f, false, false, 236f, 107.26f)
                verticalLineToRelative(41.48f)
                arcTo(52.75f, 52.75f, 0f, false, false, 196.74f, 188f)
                horizontalLineTo(59.26f)
                arcTo(52.75f, 52.75f, 0f, false, false, 20f, 148.74f)
                close()
                moveTo(236f, 99f)
                arcToRelative(44.8f, 44.8f, 0f, false, true, -31f, -31f)
                horizontalLineToRelative(31f)
                close()
                moveTo(51f, 68f)
                arcTo(44.8f, 44.8f, 0f, false, true, 20f, 99f)
                verticalLineTo(68f)
                close()
                moveTo(20f, 157f)
                arcToRelative(44.8f, 44.8f, 0f, false, true, 31f, 31f)
                horizontalLineTo(20f)
                close()
                moveToRelative(185f, 31f)
                arcToRelative(44.8f, 44.8f, 0f, false, true, 31f, -31f)
                verticalLineToRelative(31f)
                close()
            }
        }.build()
        return _Money!!
    }

@Suppress("ObjectPropertyName")
private var _Money: ImageVector? = null
