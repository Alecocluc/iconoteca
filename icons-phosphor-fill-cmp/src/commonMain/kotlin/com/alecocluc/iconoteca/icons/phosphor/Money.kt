package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Money: ImageVector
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
                moveTo(168f, 128f)
                arcToRelative(40f, 40f, 0f, true, true, -40f, -40f)
                arcTo(40f, 40f, 0f, false, true, 168f, 128f)
                close()
                moveToRelative(80f, -64f)
                verticalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(240f)
                arcTo(8f, 8f, 0f, false, true, 248f, 64f)
                close()
                moveToRelative(-16f, 46.35f)
                arcTo(56.78f, 56.78f, 0f, false, true, 193.65f, 72f)
                horizontalLineTo(62.35f)
                arcTo(56.78f, 56.78f, 0f, false, true, 24f, 110.35f)
                verticalLineToRelative(35.3f)
                arcTo(56.78f, 56.78f, 0f, false, true, 62.35f, 184f)
                horizontalLineToRelative(131.3f)
                arcTo(56.78f, 56.78f, 0f, false, true, 232f, 145.65f)
                close()
            }
        }.build()
        return _Money!!
    }

@Suppress("ObjectPropertyName")
private var _Money: ImageVector? = null
