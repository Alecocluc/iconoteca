package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.GitCommit: ImageVector
    get() {
        if (_GitCommit != null) {
            return _GitCommit!!
        }
        _GitCommit = ImageVector.Builder(
            name = "GitCommit",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248f, 122f)
                horizontalLineTo(181.66f)
                arcToRelative(54f, 54f, 0f, false, false, -107.32f, 0f)
                horizontalLineTo(8f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(74.34f)
                arcToRelative(54f, 54f, 0f, false, false, 107.32f, 0f)
                horizontalLineTo(248f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(128f, 170f)
                arcToRelative(42f, 42f, 0f, true, true, 42f, -42f)
                arcTo(42f, 42f, 0f, false, true, 128f, 170f)
                close()
            }
        }.build()
        return _GitCommit!!
    }

@Suppress("ObjectPropertyName")
private var _GitCommit: ImageVector? = null
