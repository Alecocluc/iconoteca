package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextHeader424: ImageVector
    get() {
        if (_TextHeader424 != null) {
            return _TextHeader424!!
        }
        _TextHeader424 = ImageVector.Builder(
            name = "TextHeader424",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-5f)
                horizontalLineTo(4f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(6f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(7.8f, 0.44f)
                curveToRelative(0.73f, -0.87f, 2.2f, -0.37f, 2.2f, 0.81f)
                verticalLineTo(14f)
                horizontalLineToRelative(1.1f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                horizontalLineTo(21f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-4.74f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.22f, -2.36f)
                lineToRelative(5.7f, -8.1f)
                lineToRelative(0.06f, -0.1f)
                close()
                moveTo(15.23f, 14f)
                horizontalLineTo(19f)
                verticalLineTo(8.62f)
                lineTo(15.23f, 14f)
                close()
            }
        }.build()
        return _TextHeader424!!
    }

@Suppress("ObjectPropertyName")
private var _TextHeader424: ImageVector? = null
