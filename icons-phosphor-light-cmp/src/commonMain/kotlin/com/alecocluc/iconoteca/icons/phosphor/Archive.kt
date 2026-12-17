package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Archive: ImageVector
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
                moveTo(224f, 50f)
                horizontalLineTo(32f)
                arcTo(14f, 14f, 0f, false, false, 18f, 64f)
                verticalLineTo(88f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(90f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(102f)
                horizontalLineToRelative(2f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(64f)
                arcTo(14f, 14f, 0f, false, false, 224f, 50f)
                close()
                moveTo(210f, 192f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(102f)
                horizontalLineTo(210f)
                close()
                moveTo(226f, 88f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(32f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(64f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(224f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveTo(98f, 136f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(104f)
                arcTo(6f, 6f, 0f, false, true, 98f, 136f)
                close()
            }
        }.build()
        return _Archive!!
    }

@Suppress("ObjectPropertyName")
private var _Archive: ImageVector? = null
