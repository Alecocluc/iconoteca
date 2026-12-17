package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Command: ImageVector
    get() {
        if (_Command != null) {
            return _Command!!
        }
        _Command = ImageVector.Builder(
            name = "Command",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 140f)
                horizontalLineTo(164f)
                verticalLineTo(116f)
                horizontalLineToRelative(16f)
                arcToRelative(40f, 40f, 0f, true, false, -40f, -40f)
                verticalLineTo(92f)
                horizontalLineTo(116f)
                verticalLineTo(76f)
                arcToRelative(40f, 40f, 0f, true, false, -40f, 40f)
                horizontalLineTo(92f)
                verticalLineToRelative(24f)
                horizontalLineTo(76f)
                arcToRelative(40f, 40f, 0f, true, false, 40f, 40f)
                verticalLineTo(164f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(16f)
                arcToRelative(40f, 40f, 0f, true, false, 40f, -40f)
                close()
                moveTo(164f, 76f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, 16f)
                horizontalLineTo(164f)
                close()
                moveTo(60f, 76f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                verticalLineTo(92f)
                horizontalLineTo(76f)
                arcTo(16f, 16f, 0f, false, true, 60f, 76f)
                close()
                moveTo(92f, 180f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                horizontalLineTo(92f)
                close()
                moveToRelative(24f, -64f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(24f)
                horizontalLineTo(116f)
                close()
                moveToRelative(64f, 80f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(164f)
                horizontalLineToRelative(16f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, 32f)
                close()
            }
        }.build()
        return _Command!!
    }

@Suppress("ObjectPropertyName")
private var _Command: ImageVector? = null
