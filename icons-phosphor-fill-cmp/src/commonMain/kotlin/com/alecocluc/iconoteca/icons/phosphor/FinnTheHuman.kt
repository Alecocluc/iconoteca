package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.FinnTheHuman: ImageVector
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
                moveTo(176f, 140f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 176f, 140f)
                close()
                moveTo(92f, 128f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 92f, 128f)
                close()
                moveTo(240f, 64f)
                verticalLineToRelative(80f)
                arcToRelative(72.08f, 72.08f, 0f, false, true, -72f, 72f)
                horizontalLineTo(88f)
                arcToRelative(72.08f, 72.08f, 0f, false, true, -72f, -72f)
                verticalLineTo(64f)
                arcToRelative(32f, 32f, 0f, false, true, 63f, -8f)
                horizontalLineToRelative(98f)
                arcToRelative(32f, 32f, 0f, false, true, 63f, 8f)
                close()
                moveToRelative(-40f, 72f)
                arcToRelative(32f, 32f, 0f, false, false, -32f, -32f)
                horizontalLineTo(88f)
                arcToRelative(32f, 32f, 0f, false, false, -32f, 32f)
                verticalLineToRelative(8f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, 32f)
                horizontalLineToRelative(80f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, -32f)
                close()
            }
        }.build()
        return _FinnTheHuman!!
    }

@Suppress("ObjectPropertyName")
private var _FinnTheHuman: ImageVector? = null
