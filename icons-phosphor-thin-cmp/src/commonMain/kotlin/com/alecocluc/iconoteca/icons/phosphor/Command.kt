package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Command: ImageVector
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
                moveTo(180f, 148f)
                horizontalLineTo(156f)
                verticalLineTo(108f)
                horizontalLineToRelative(24f)
                arcToRelative(32f, 32f, 0f, true, false, -32f, -32f)
                verticalLineToRelative(24f)
                horizontalLineTo(108f)
                verticalLineTo(76f)
                arcToRelative(32f, 32f, 0f, true, false, -32f, 32f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(40f)
                horizontalLineTo(76f)
                arcToRelative(32f, 32f, 0f, true, false, 32f, 32f)
                verticalLineTo(156f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(24f)
                arcToRelative(32f, 32f, 0f, true, false, 32f, -32f)
                close()
                moveTo(156f, 76f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, 24f)
                horizontalLineTo(156f)
                close()
                moveTo(52f, 76f)
                arcToRelative(24f, 24f, 0f, false, true, 48f, 0f)
                verticalLineToRelative(24f)
                horizontalLineTo(76f)
                arcTo(24f, 24f, 0f, false, true, 52f, 76f)
                close()
                moveToRelative(48f, 104f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, -24f)
                horizontalLineToRelative(24f)
                close()
                moveToRelative(8f, -72f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(40f)
                horizontalLineTo(108f)
                close()
                moveToRelative(72f, 96f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, -24f)
                verticalLineTo(156f)
                horizontalLineToRelative(24f)
                arcToRelative(24f, 24f, 0f, false, true, 0f, 48f)
                close()
            }
        }.build()
        return _Command!!
    }

@Suppress("ObjectPropertyName")
private var _Command: ImageVector? = null
