package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Command: ImageVector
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
                moveTo(180f, 146f)
                horizontalLineTo(158f)
                verticalLineTo(110f)
                horizontalLineToRelative(22f)
                arcToRelative(34f, 34f, 0f, true, false, -34f, -34f)
                verticalLineTo(98f)
                horizontalLineTo(110f)
                verticalLineTo(76f)
                arcToRelative(34f, 34f, 0f, true, false, -34f, 34f)
                horizontalLineTo(98f)
                verticalLineToRelative(36f)
                horizontalLineTo(76f)
                arcToRelative(34f, 34f, 0f, true, false, 34f, 34f)
                verticalLineTo(158f)
                horizontalLineToRelative(36f)
                verticalLineToRelative(22f)
                arcToRelative(34f, 34f, 0f, true, false, 34f, -34f)
                close()
                moveTo(158f, 76f)
                arcToRelative(22f, 22f, 0f, true, true, 22f, 22f)
                horizontalLineTo(158f)
                close()
                moveTo(54f, 76f)
                arcToRelative(22f, 22f, 0f, false, true, 44f, 0f)
                verticalLineTo(98f)
                horizontalLineTo(76f)
                arcTo(22f, 22f, 0f, false, true, 54f, 76f)
                close()
                moveTo(98f, 180f)
                arcToRelative(22f, 22f, 0f, true, true, -22f, -22f)
                horizontalLineTo(98f)
                close()
                moveToRelative(12f, -70f)
                horizontalLineToRelative(36f)
                verticalLineToRelative(36f)
                horizontalLineTo(110f)
                close()
                moveToRelative(70f, 92f)
                arcToRelative(22f, 22f, 0f, false, true, -22f, -22f)
                verticalLineTo(158f)
                horizontalLineToRelative(22f)
                arcToRelative(22f, 22f, 0f, false, true, 0f, 44f)
                close()
            }
        }.build()
        return _Command!!
    }

@Suppress("ObjectPropertyName")
private var _Command: ImageVector? = null
