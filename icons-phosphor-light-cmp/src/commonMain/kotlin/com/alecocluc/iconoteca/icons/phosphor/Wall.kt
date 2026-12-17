package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Wall: ImageVector
    get() {
        if (_Wall != null) {
            return _Wall!!
        }
        _Wall = ImageVector.Builder(
            name = "Wall",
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
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(200f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineTo(224f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(56f)
                arcTo(6f, 6f, 0f, false, false, 224f, 50f)
                close()
                moveTo(86f, 146f)
                verticalLineTo(110f)
                horizontalLineToRelative(84f)
                verticalLineToRelative(36f)
                close()
                moveToRelative(-48f, 0f)
                verticalLineTo(110f)
                horizontalLineTo(74f)
                verticalLineToRelative(36f)
                close()
                moveToRelative(144f, -36f)
                horizontalLineToRelative(36f)
                verticalLineToRelative(36f)
                horizontalLineTo(182f)
                close()
                moveToRelative(36f, -12f)
                horizontalLineTo(134f)
                verticalLineTo(62f)
                horizontalLineToRelative(84f)
                close()
                moveTo(122f, 62f)
                verticalLineTo(98f)
                horizontalLineTo(38f)
                verticalLineTo(62f)
                close()
                moveTo(38f, 158f)
                horizontalLineToRelative(84f)
                verticalLineToRelative(36f)
                horizontalLineTo(38f)
                close()
                moveToRelative(96f, 36f)
                verticalLineTo(158f)
                horizontalLineToRelative(84f)
                verticalLineToRelative(36f)
                close()
            }
        }.build()
        return _Wall!!
    }

@Suppress("ObjectPropertyName")
private var _Wall: ImageVector? = null
