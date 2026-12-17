package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.GitFork: ImageVector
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
                moveTo(222f, 64f)
                arcToRelative(30f, 30f, 0f, true, false, -36f, 29.4f)
                verticalLineTo(104f)
                arcToRelative(18f, 18f, 0f, false, true, -18f, 18f)
                horizontalLineTo(88f)
                arcToRelative(18f, 18f, 0f, false, true, -18f, -18f)
                verticalLineTo(93.4f)
                arcToRelative(30f, 30f, 0f, true, false, -12f, 0f)
                verticalLineTo(104f)
                arcToRelative(30f, 30f, 0f, false, false, 30f, 30f)
                horizontalLineToRelative(34f)
                verticalLineToRelative(28.6f)
                arcToRelative(30f, 30f, 0f, true, false, 12f, 0f)
                verticalLineTo(134f)
                horizontalLineToRelative(34f)
                arcToRelative(30f, 30f, 0f, false, false, 30f, -30f)
                verticalLineTo(93.4f)
                arcTo(30.05f, 30.05f, 0f, false, false, 222f, 64f)
                close()
                moveTo(46f, 64f)
                arcTo(18f, 18f, 0f, true, true, 64f, 82f)
                arcTo(18f, 18f, 0f, false, true, 46f, 64f)
                close()
                moveTo(146f, 192f)
                arcToRelative(18f, 18f, 0f, true, true, -18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 146f, 192f)
                close()
                moveTo(192f, 82f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 192f, 82f)
                close()
            }
        }.build()
        return _GitFork!!
    }

@Suppress("ObjectPropertyName")
private var _GitFork: ImageVector? = null
