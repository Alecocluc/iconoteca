package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextColumnOneWideLightning16: ImageVector
    get() {
        if (_TextColumnOneWideLightning16 != null) {
            return _TextColumnOneWideLightning16!!
        }
        _TextColumnOneWideLightning16 = ImageVector.Builder(
            name = "TextColumnOneWideLightning16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-11f)
                close()
                moveToRelative(0f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(6.67f)
                lineToRelative(0.03f, -0.08f)
                arcTo(1.5f, 1.5f, 0f, false, true, 10.58f, 6f)
                horizontalLineTo(2.5f)
                close()
                moveToRelative(0f, 3f)
                horizontalLineToRelative(5.83f)
                lineToRelative(-0.41f, 1f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(0f, 3f)
                horizontalLineToRelative(4.59f)
                curveToRelative(-0.12f, 0.34f, -0.11f, 0.7f, 0f, 1f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(6f, 1.01f)
                horizontalLineToRelative(1.75f)
                lineToRelative(-0.59f, 2.37f)
                curveToRelative(-0.12f, 0.48f, 0.46f, 0.82f, 0.83f, 0.48f)
                lineToRelative(4.87f, -4.55f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.51f, -1.3f)
                horizontalLineToRelative(-1.1f)
                lineToRelative(0.78f, -2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, -0.66f)
                horizontalLineToRelative(-3.48f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.46f, 0.3f)
                lineToRelative(-2.08f, 5.02f)
                curveToRelative(-0.14f, 0.33f, 0.1f, 0.7f, 0.46f, 0.7f)
                close()
            }
        }.build()
        return _TextColumnOneWideLightning16!!
    }

@Suppress("ObjectPropertyName")
private var _TextColumnOneWideLightning16: ImageVector? = null
