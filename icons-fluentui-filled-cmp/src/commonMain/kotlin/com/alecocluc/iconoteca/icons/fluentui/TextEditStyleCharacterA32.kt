package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextEditStyleCharacterA32: ImageVector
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
                moveTo(21.26f, 11.33f)
                arcToRelative(4.54f, 4.54f, 0f, false, true, 6.41f, 6.41f)
                lineToRelative(-9.41f, 9.42f)
                arcToRelative(4f, 4f, 0f, false, true, -1.73f, 1.02f)
                lineToRelative(-6.26f, 1.78f)
                arcToRelative(1f, 1f, 0f, false, true, -1.23f, -1.23f)
                lineToRelative(1.78f, -6.25f)
                arcToRelative(4f, 4f, 0f, false, true, 1.02f, -1.73f)
                lineToRelative(9.42f, -9.42f)
                close()
                moveTo(9.5f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0.92f, 0.61f)
                lineToRelative(5.19f, 12.26f)
                lineToRelative(-1.53f, 1.52f)
                lineTo(12.65f, 13f)
                horizontalLineToRelative(-6.3f)
                lineToRelative(-1.43f, 3.39f)
                arcToRelative(1f, 1f, 0f, false, true, -1.84f, -0.78f)
                lineToRelative(5.5f, -13f)
                arcTo(1f, 1f, 0f, false, true, 9.5f, 2f)
                close()
                moveToRelative(-2.3f, 9f)
                horizontalLineToRelative(4.6f)
                lineTo(9.5f, 5.57f)
                lineTo(7.2f, 11f)
                close()
            }
        }.build()
        return _TextEditStyleCharacterA32!!
    }

@Suppress("ObjectPropertyName")
private var _TextEditStyleCharacterA32: ImageVector? = null
