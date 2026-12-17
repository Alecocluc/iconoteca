package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.GitCommit: ImageVector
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
                moveTo(248f, 124f)
                horizontalLineTo(179.83f)
                arcToRelative(52f, 52f, 0f, false, false, -103.66f, 0f)
                horizontalLineTo(8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(76.17f)
                arcToRelative(52f, 52f, 0f, false, false, 103.66f, 0f)
                horizontalLineTo(248f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(128f, 172f)
                arcToRelative(44f, 44f, 0f, true, true, 44f, -44f)
                arcTo(44.05f, 44.05f, 0f, false, true, 128f, 172f)
                close()
            }
        }.build()
        return _GitCommit!!
    }

@Suppress("ObjectPropertyName")
private var _GitCommit: ImageVector? = null
