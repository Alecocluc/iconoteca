package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FinnTheHuman: ImageVector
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
                moveTo(168f, 100f)
                horizontalLineTo(88f)
                arcToRelative(36f, 36f, 0f, false, false, -36f, 36f)
                verticalLineToRelative(8f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, 36f)
                horizontalLineToRelative(80f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, -36f)
                verticalLineToRelative(-8f)
                arcTo(36f, 36f, 0f, false, false, 168f, 100f)
                close()
                moveToRelative(28f, 44f)
                arcToRelative(28f, 28f, 0f, false, true, -28f, 28f)
                horizontalLineTo(88f)
                arcToRelative(28f, 28f, 0f, false, true, -28f, -28f)
                verticalLineToRelative(-8f)
                arcToRelative(28f, 28f, 0f, false, true, 28f, -28f)
                horizontalLineToRelative(80f)
                arcToRelative(28f, 28f, 0f, false, true, 28f, 28f)
                close()
                moveTo(208f, 36f)
                arcToRelative(28f, 28f, 0f, false, false, -27.71f, 24f)
                horizontalLineTo(75.71f)
                arcTo(28f, 28f, 0f, false, false, 20f, 64f)
                verticalLineToRelative(80f)
                arcToRelative(68.07f, 68.07f, 0f, false, false, 68f, 68f)
                horizontalLineToRelative(80f)
                arcToRelative(68.07f, 68.07f, 0f, false, false, 68f, -68f)
                verticalLineTo(64f)
                arcTo(28f, 28f, 0f, false, false, 208f, 36f)
                close()
                moveToRelative(20f, 108f)
                arcToRelative(60.07f, 60.07f, 0f, false, true, -60f, 60f)
                horizontalLineTo(88f)
                arcToRelative(60.07f, 60.07f, 0f, false, true, -60f, -60f)
                verticalLineTo(64f)
                arcToRelative(20f, 20f, 0f, false, true, 40f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                arcToRelative(20f, 20f, 0f, false, true, 40f, 0f)
                close()
                moveToRelative(-128f, -4f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 100f, 140f)
                close()
                moveToRelative(72f, 0f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 172f, 140f)
                close()
            }
        }.build()
        return _FinnTheHuman!!
    }

@Suppress("ObjectPropertyName")
private var _FinnTheHuman: ImageVector? = null
