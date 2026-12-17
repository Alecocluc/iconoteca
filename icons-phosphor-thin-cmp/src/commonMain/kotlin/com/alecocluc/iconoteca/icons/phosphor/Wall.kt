package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Wall: ImageVector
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
                moveTo(224f, 52f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(56f)
                arcTo(4f, 4f, 0f, false, false, 224f, 52f)
                close()
                moveTo(84f, 148f)
                verticalLineTo(108f)
                horizontalLineToRelative(88f)
                verticalLineToRelative(40f)
                close()
                moveToRelative(-48f, 0f)
                verticalLineTo(108f)
                horizontalLineTo(76f)
                verticalLineToRelative(40f)
                close()
                moveToRelative(144f, -40f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(40f)
                horizontalLineTo(180f)
                close()
                moveToRelative(40f, -8f)
                horizontalLineTo(132f)
                verticalLineTo(60f)
                horizontalLineToRelative(88f)
                close()
                moveTo(124f, 60f)
                verticalLineToRelative(40f)
                horizontalLineTo(36f)
                verticalLineTo(60f)
                close()
                moveTo(36f, 156f)
                horizontalLineToRelative(88f)
                verticalLineToRelative(40f)
                horizontalLineTo(36f)
                close()
                moveToRelative(96f, 40f)
                verticalLineTo(156f)
                horizontalLineToRelative(88f)
                verticalLineToRelative(40f)
                close()
            }
        }.build()
        return _Wall!!
    }

@Suppress("ObjectPropertyName")
private var _Wall: ImageVector? = null
