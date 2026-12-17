package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextAsterisk16: ImageVector
    get() {
        if (_TextAsterisk16 != null) {
            return _TextAsterisk16!!
        }
        _TextAsterisk16 = ImageVector.Builder(
            name = "TextAsterisk16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 14.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(9.81f)
                lineToRelative(-2.6f, 2.61f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.07f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineToRelative(2.6f, -2.61f)
                horizontalLineTo(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3.69f)
                lineToRelative(-2.61f, -2.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.53f, -1.29f)
                curveToRelative(0.2f, 0f, 0.39f, 0.08f, 0.53f, 0.22f)
                lineToRelative(2.6f, 2.6f)
                verticalLineTo(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(3.69f)
                lineToRelative(2.62f, -2.61f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineTo(9.8f, 7.25f)
                horizontalLineToRelative(3.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(9.8f)
                lineToRelative(2.6f, 2.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.05f, 1.07f)
                lineToRelative(-2.61f, -2.6f)
                verticalLineToRelative(3.68f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                close()
            }
        }.build()
        return _TextAsterisk16!!
    }

@Suppress("ObjectPropertyName")
private var _TextAsterisk16: ImageVector? = null
