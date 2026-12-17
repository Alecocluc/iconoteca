package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.GitFork: ImageVector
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
                moveTo(228f, 64f)
                arcToRelative(36f, 36f, 0f, true, false, -48f, 33.94f)
                verticalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(97.94f)
                arcToRelative(36f, 36f, 0f, true, false, -24f, 0f)
                verticalLineTo(104f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, 36f)
                horizontalLineToRelative(28f)
                verticalLineToRelative(18.06f)
                arcToRelative(36f, 36f, 0f, true, false, 24f, 0f)
                verticalLineTo(140f)
                horizontalLineToRelative(28f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, -36f)
                verticalLineTo(97.94f)
                arcTo(36.07f, 36.07f, 0f, false, false, 228f, 64f)
                close()
                moveTo(64f, 52f)
                arcTo(12f, 12f, 0f, true, true, 52f, 64f)
                arcTo(12f, 12f, 0f, false, true, 64f, 52f)
                close()
                moveToRelative(64f, 152f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 128f, 204f)
                close()
                moveTo(192f, 76f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 192f, 76f)
                close()
            }
        }.build()
        return _GitFork!!
    }

@Suppress("ObjectPropertyName")
private var _GitFork: ImageVector? = null
