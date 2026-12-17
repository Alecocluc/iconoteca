package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentCopy16: ImageVector
    get() {
        if (_DocumentCopy16 != null) {
            return _DocumentCopy16!!
        }
        _DocumentCopy16 = ImageVector.Builder(
            name = "DocumentCopy16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 4.5f)
                verticalLineTo(1f)
                horizontalLineTo(6.5f)
                curveTo(5.67f, 1f, 5f, 1.67f, 5f, 2.5f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(6f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(-3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 9f, 4.5f)
                close()
                moveToRelative(1f, 0f)
                verticalLineTo(1.25f)
                lineTo(13.75f, 5f)
                horizontalLineTo(10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(3f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                verticalLineToRelative(8.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 14f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(6.56f)
                arcTo(3.56f, 3.56f, 0f, false, true, 3f, 11.44f)
                verticalLineTo(4f)
                close()
            }
        }.build()
        return _DocumentCopy16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentCopy16: ImageVector? = null
