package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Info: ImageVector
    get() {
        if (_Info != null) {
            return _Info!!
        }
        _Info = ImageVector.Builder(
            name = "Info",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(108f, 84f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 108f, 84f)
                close()
                moveToRelative(128f, 44f)
                arcTo(108f, 108f, 0f, true, true, 128f, 20f)
                arcTo(108.12f, 108.12f, 0f, false, true, 236f, 128f)
                close()
                moveToRelative(-24f, 0f)
                arcToRelative(84f, 84f, 0f, true, false, -84f, 84f)
                arcTo(84.09f, 84.09f, 0f, false, false, 212f, 128f)
                close()
                moveToRelative(-72f, 36.68f)
                verticalLineTo(132f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                arcToRelative(12f, 12f, 0f, false, false, -4f, 23.32f)
                verticalLineTo(168f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                arcToRelative(12f, 12f, 0f, false, false, 4f, -23.32f)
                close()
            }
        }.build()
        return _Info!!
    }

@Suppress("ObjectPropertyName")
private var _Info: ImageVector? = null
