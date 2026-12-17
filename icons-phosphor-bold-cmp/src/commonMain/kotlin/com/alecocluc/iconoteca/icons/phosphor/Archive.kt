package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Archive: ImageVector
    get() {
        if (_Archive != null) {
            return _Archive!!
        }
        _Archive = ImageVector.Builder(
            name = "Archive",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 44f)
                horizontalLineTo(32f)
                arcTo(20f, 20f, 0f, false, false, 12f, 64f)
                verticalLineTo(88f)
                arcToRelative(20f, 20f, 0f, false, false, 16f, 19.6f)
                verticalLineTo(192f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(107.6f)
                arcTo(20f, 20f, 0f, false, false, 244f, 88f)
                verticalLineTo(64f)
                arcTo(20f, 20f, 0f, false, false, 224f, 44f)
                close()
                moveTo(36f, 68f)
                horizontalLineTo(220f)
                verticalLineTo(84f)
                horizontalLineTo(36f)
                close()
                moveTo(52f, 188f)
                verticalLineTo(108f)
                horizontalLineTo(204f)
                verticalLineToRelative(80f)
                close()
                moveToRelative(112f, -52f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(48f)
                arcTo(12f, 12f, 0f, false, true, 164f, 136f)
                close()
            }
        }.build()
        return _Archive!!
    }

@Suppress("ObjectPropertyName")
private var _Archive: ImageVector? = null
