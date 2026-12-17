package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.DotsSix: ImageVector
    get() {
        if (_DotsSix != null) {
            return _DotsSix!!
        }
        _DotsSix = ImageVector.Builder(
            name = "DotsSix",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(76f, 92f)
                arcTo(16f, 16f, 0f, true, true, 60f, 76f)
                arcTo(16f, 16f, 0f, false, true, 76f, 92f)
                close()
                moveToRelative(52f, -16f)
                arcToRelative(16f, 16f, 0f, true, false, 16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 128f, 76f)
                close()
                moveToRelative(68f, 32f)
                arcToRelative(16f, 16f, 0f, true, false, -16f, -16f)
                arcTo(16f, 16f, 0f, false, false, 196f, 108f)
                close()
                moveTo(60f, 148f)
                arcToRelative(16f, 16f, 0f, true, false, 16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 60f, 148f)
                close()
                moveToRelative(68f, 0f)
                arcToRelative(16f, 16f, 0f, true, false, 16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 128f, 148f)
                close()
                moveToRelative(68f, 0f)
                arcToRelative(16f, 16f, 0f, true, false, 16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 196f, 148f)
                close()
            }
        }.build()
        return _DotsSix!!
    }

@Suppress("ObjectPropertyName")
private var _DotsSix: ImageVector? = null
