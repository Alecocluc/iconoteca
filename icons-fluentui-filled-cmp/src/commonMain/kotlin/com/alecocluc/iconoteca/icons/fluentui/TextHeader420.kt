package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextHeader420: ImageVector
    get() {
        if (_TextHeader420 != null) {
            return _TextHeader420!!
        }
        _TextHeader420 = ImageVector.Builder(
            name = "TextHeader420",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.75f, 4f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(10.5f)
                horizontalLineTo(3f)
                verticalLineToRelative(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(9f)
                horizontalLineToRelative(5f)
                verticalLineTo(4.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(7.03f, 0.33f)
                curveToRelative(0.6f, -0.63f, 1.72f, -0.23f, 1.72f, 0.7f)
                verticalLineTo(12f)
                horizontalLineToRelative(1.33f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(17.5f)
                verticalLineToRelative(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(13.5f)
                horizontalLineToRelative(-4.53f)
                arcToRelative(1f, 1f, 0f, false, true, -0.83f, -1.56f)
                lineToRelative(5.03f, -7.47f)
                lineToRelative(0.11f, -0.14f)
                close()
                moveTo(12.41f, 12f)
                horizontalLineTo(16f)
                verticalLineTo(6.66f)
                lineTo(12.4f, 12f)
                close()
            }
        }.build()
        return _TextHeader420!!
    }

@Suppress("ObjectPropertyName")
private var _TextHeader420: ImageVector? = null
