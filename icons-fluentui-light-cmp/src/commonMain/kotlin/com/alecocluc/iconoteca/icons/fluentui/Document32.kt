package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Document32: ImageVector
    get() {
        if (_Document32 != null) {
            return _Document32!!
        }
        _Document32 = ImageVector.Builder(
            name = "Document32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(7f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                close()
                moveToRelative(19.93f, 7f)
                horizontalLineTo(19f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(3.07f)
                arcToRelative(2f, 2f, 0f, false, true, 0.88f, 0.52f)
                lineToRelative(7.53f, 7.53f)
                arcToRelative(2f, 2f, 0f, false, true, 0.52f, 0.88f)
                close()
                moveTo(8f, 2f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(22f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(16f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(12.54f)
                arcToRelative(3f, 3f, 0f, false, false, -0.88f, -2.13f)
                lineTo(18.6f, 2.88f)
                arcTo(3f, 3f, 0f, false, false, 16.46f, 2f)
                horizontalLineTo(8f)
                close()
            }
        }.build()
        return _Document32!!
    }

@Suppress("ObjectPropertyName")
private var _Document32: ImageVector? = null
