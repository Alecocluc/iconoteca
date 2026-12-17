package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CodePy16: ImageVector
    get() {
        if (_CodePy16 != null) {
            return _CodePy16!!
        }
        _CodePy16 = ImageVector.Builder(
            name = "CodePy16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 4f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(1.75f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, -4.5f)
                close()
                moveToRelative(0f, 3.5f)
                horizontalLineTo(4f)
                verticalLineTo(5f)
                horizontalLineToRelative(1.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, 2.5f)
                close()
                moveToRelative(8.66f, -2.71f)
                lineTo(12f, 8.16f)
                verticalLineToRelative(3.34f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(8.16f)
                lineTo(8.6f, 4.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.29f, -0.78f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.52f, 0.2f)
                lineToRelative(2.09f, 2.93f)
                lineToRelative(2.1f, -2.93f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.8f, 0.58f)
                close()
            }
        }.build()
        return _CodePy16!!
    }

@Suppress("ObjectPropertyName")
private var _CodePy16: ImageVector? = null
