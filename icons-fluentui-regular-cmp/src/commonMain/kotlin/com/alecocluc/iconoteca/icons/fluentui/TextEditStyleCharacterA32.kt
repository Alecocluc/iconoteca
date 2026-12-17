package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextEditStyleCharacterA32: ImageVector
    get() {
        if (_TextEditStyleCharacterA32 != null) {
            return _TextEditStyleCharacterA32!!
        }
        _TextEditStyleCharacterA32 = ImageVector.Builder(
            name = "TextEditStyleCharacterA32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.42f, 2.61f)
                arcToRelative(1f, 1f, 0f, false, false, -1.84f, 0f)
                lineToRelative(-5.5f, 13f)
                arcToRelative(1f, 1f, 0f, true, false, 1.84f, 0.78f)
                lineTo(6.36f, 13f)
                horizontalLineToRelative(6.29f)
                lineToRelative(1.43f, 3.39f)
                lineToRelative(1.53f, -1.52f)
                lineTo(10.42f, 2.6f)
                close()
                moveTo(9.5f, 5.57f)
                lineTo(11.8f, 11f)
                horizontalLineTo(7.2f)
                lineToRelative(2.3f, -5.43f)
                close()
                moveToRelative(18.17f, 5.76f)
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
            }
        }.build()
        return _TextEditStyleCharacterA32!!
    }

@Suppress("ObjectPropertyName")
private var _TextEditStyleCharacterA32: ImageVector? = null
