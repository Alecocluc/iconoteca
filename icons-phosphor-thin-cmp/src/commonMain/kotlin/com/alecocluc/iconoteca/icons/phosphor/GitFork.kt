package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.GitFork: ImageVector
    get() {
        if (_GitFork != null) {
            return _GitFork!!
        }
        _GitFork = ImageVector.Builder(
            name = "GitFork",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 64f)
                arcToRelative(28f, 28f, 0f, true, false, -32f, 27.71f)
                verticalLineTo(104f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(88f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(91.71f)
                arcToRelative(28f, 28f, 0f, true, false, -8f, 0f)
                verticalLineTo(104f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, 28f)
                horizontalLineToRelative(36f)
                verticalLineToRelative(32.29f)
                arcToRelative(28f, 28f, 0f, true, false, 8f, 0f)
                verticalLineTo(132f)
                horizontalLineToRelative(36f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, -28f)
                verticalLineTo(91.71f)
                arcTo(28f, 28f, 0f, false, false, 220f, 64f)
                close()
                moveTo(44f, 64f)
                arcTo(20f, 20f, 0f, true, true, 64f, 84f)
                arcTo(20f, 20f, 0f, false, true, 44f, 64f)
                close()
                moveTo(148f, 192f)
                arcToRelative(20f, 20f, 0f, true, true, -20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 148f, 192f)
                close()
                moveTo(192f, 84f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 192f, 84f)
                close()
            }
        }.build()
        return _GitFork!!
    }

@Suppress("ObjectPropertyName")
private var _GitFork: ImageVector? = null
