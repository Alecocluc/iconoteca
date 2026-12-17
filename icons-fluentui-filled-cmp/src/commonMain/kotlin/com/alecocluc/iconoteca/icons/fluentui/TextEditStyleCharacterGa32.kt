package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextEditStyleCharacterGa32: ImageVector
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
                moveTo(15f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(4.47f)
                lineToRelative(-2f, 2f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveTo(4f, 15f)
                arcToRelative(1f, 1f, 0f, false, true, -0.21f, -1.98f)
                curveToRelative(0.24f, -0.05f, 5.6f, -1.3f, 6.16f, -7.02f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                curveToRelative(0f, 8.12f, -7.55f, 9.92f, -7.79f, 9.98f)
                curveToRelative(-0.07f, 0.02f, -0.14f, 0.02f, -0.21f, 0.02f)
                close()
                moveToRelative(23.67f, -3.67f)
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
            }
        }.build()
        return _TextEditStyleCharacterGa32!!
    }

@Suppress("ObjectPropertyName")
private var _TextEditStyleCharacterGa32: ImageVector? = null
