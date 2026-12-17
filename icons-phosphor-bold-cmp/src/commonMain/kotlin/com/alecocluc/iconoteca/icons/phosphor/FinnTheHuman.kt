package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FinnTheHuman: ImageVector
    get() {
        if (_FinnTheHuman != null) {
            return _FinnTheHuman!!
        }
        _FinnTheHuman = ImageVector.Builder(
            name = "FinnTheHuman",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 88f)
                horizontalLineTo(96f)
                arcToRelative(52f, 52f, 0f, false, false, 0f, 104f)
                horizontalLineToRelative(64f)
                arcToRelative(52f, 52f, 0f, false, false, 0f, -104f)
                close()
                moveToRelative(0f, 80f)
                horizontalLineTo(96f)
                arcToRelative(28f, 28f, 0f, false, true, 0f, -56f)
                horizontalLineToRelative(64f)
                arcToRelative(28f, 28f, 0f, false, true, 0f, 56f)
                close()
                moveToRelative(-48f, -28f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 112f, 140f)
                close()
                moveToRelative(64f, 0f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 176f, 140f)
                close()
                moveTo(212f, 28f)
                arcToRelative(36f, 36f, 0f, false, false, -33.94f, 24f)
                horizontalLineTo(77.94f)
                arcTo(36f, 36f, 0f, false, false, 8f, 64f)
                verticalLineToRelative(76f)
                arcToRelative(88.1f, 88.1f, 0f, false, false, 88f, 88f)
                horizontalLineToRelative(64f)
                arcToRelative(88.1f, 88.1f, 0f, false, false, 88f, -88f)
                verticalLineTo(64f)
                arcTo(36f, 36f, 0f, false, false, 212f, 28f)
                close()
                moveToRelative(12f, 112f)
                arcToRelative(64.07f, 64.07f, 0f, false, true, -64f, 64f)
                horizontalLineTo(96f)
                arcToRelative(64.07f, 64.07f, 0f, false, true, -64f, -64f)
                verticalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                arcTo(12f, 12f, 0f, false, false, 68f, 76f)
                horizontalLineTo(188f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
            }
        }.build()
        return _FinnTheHuman!!
    }

@Suppress("ObjectPropertyName")
private var _FinnTheHuman: ImageVector? = null
