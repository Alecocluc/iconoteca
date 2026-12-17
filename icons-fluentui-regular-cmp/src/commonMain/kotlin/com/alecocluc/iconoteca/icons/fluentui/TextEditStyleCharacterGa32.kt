package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextEditStyleCharacterGa32: ImageVector
    get() {
        if (_TextEditStyleCharacterGa32 != null) {
            return _TextEditStyleCharacterGa32!!
        }
        _TextEditStyleCharacterGa32 = ImageVector.Builder(
            name = "TextEditStyleCharacterGa32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 4f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(12.47f)
                lineToRelative(2f, -2f)
                verticalLineTo(10f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-2f)
                verticalLineTo(4f)
                close()
                moveToRelative(11.67f, 7.33f)
                arcToRelative(4.54f, 4.54f, 0f, false, false, -6.41f, 0f)
                lineToRelative(-9.42f, 9.42f)
                arcToRelative(4f, 4f, 0f, false, false, -1.02f, 1.73f)
                lineToRelative(-1.78f, 6.25f)
                arcToRelative(1f, 1f, 0f, false, false, 1.23f, 1.23f)
                lineToRelative(6.26f, -1.78f)
                arcToRelative(4f, 4f, 0f, false, false, 1.73f, -1.02f)
                lineToRelative(9.41f, -9.42f)
                arcToRelative(4.54f, 4.54f, 0f, false, false, 0f, -6.41f)
                close()
                moveToRelative(-5f, 1.41f)
                arcToRelative(2.54f, 2.54f, 0f, false, true, 3.59f, 3.59f)
                lineToRelative(-9.42f, 9.42f)
                arcToRelative(2f, 2f, 0f, false, true, -0.86f, 0.5f)
                lineToRelative(-4.53f, 1.3f)
                lineToRelative(1.3f, -4.52f)
                arcToRelative(2f, 2f, 0f, false, true, 0.5f, -0.87f)
                lineToRelative(9.42f, -9.42f)
                close()
                moveTo(3.02f, 14.21f)
                arcTo(1f, 1f, 0f, false, false, 4f, 15f)
                curveToRelative(0.07f, 0f, 0.14f, 0f, 0.21f, -0.02f)
                curveTo(4.45f, 14.92f, 12f, 13.12f, 12f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5.95f)
                curveToRelative(-0.56f, 5.72f, -5.92f, 6.97f, -6.16f, 7.02f)
                arcToRelative(1f, 1f, 0f, false, false, -0.77f, 1.19f)
                close()
            }
        }.build()
        return _TextEditStyleCharacterGa32!!
    }

@Suppress("ObjectPropertyName")
private var _TextEditStyleCharacterGa32: ImageVector? = null
