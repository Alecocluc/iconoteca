package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextAsterisk20: ImageVector
    get() {
        if (_TextAsterisk20 != null) {
            return _TextAsterisk20!!
        }
        _TextAsterisk20 = ImageVector.Builder(
            name = "TextAsterisk20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.6f, 2.5f)
                arcToRelative(0.6f, 0.6f, 0f, true, false, -1.2f, 0f)
                verticalLineToRelative(6.05f)
                lineTo(5.12f, 4.27f)
                arcToRelative(0.6f, 0.6f, 0f, true, false, -0.85f, 0.85f)
                lineTo(8.55f, 9.4f)
                horizontalLineTo(2.5f)
                arcToRelative(0.6f, 0.6f, 0f, true, false, 0f, 1.2f)
                horizontalLineToRelative(6.05f)
                lineToRelative(-4.28f, 4.28f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, 0.85f, 0.85f)
                lineToRelative(4.28f, -4.28f)
                verticalLineToRelative(6.05f)
                arcToRelative(0.6f, 0.6f, 0f, true, false, 1.2f, 0f)
                verticalLineToRelative(-6.05f)
                lineToRelative(4.28f, 4.28f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, 0.85f, -0.85f)
                lineToRelative(-4.28f, -4.28f)
                horizontalLineToRelative(6.05f)
                arcToRelative(0.6f, 0.6f, 0f, true, false, 0f, -1.2f)
                horizontalLineToRelative(-6.05f)
                lineToRelative(4.28f, -4.28f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, -0.85f, -0.85f)
                lineTo(10.6f, 8.55f)
                verticalLineTo(2.5f)
                close()
            }
        }.build()
        return _TextAsterisk20!!
    }

@Suppress("ObjectPropertyName")
private var _TextAsterisk20: ImageVector? = null
