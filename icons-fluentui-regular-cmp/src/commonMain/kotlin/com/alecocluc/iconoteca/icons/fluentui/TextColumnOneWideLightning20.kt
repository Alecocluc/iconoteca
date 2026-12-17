package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextColumnOneWideLightning20: ImageVector
    get() {
        if (_TextColumnOneWideLightning20 != null) {
            return _TextColumnOneWideLightning20!!
        }
        _TextColumnOneWideLightning20 = ImageVector.Builder(
            name = "TextColumnOneWideLightning20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-13f)
                close()
                moveToRelative(0f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-13f)
                close()
                moveToRelative(0f, 7f)
                horizontalLineToRelative(7f)
                lineToRelative(0.42f, -1f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveToRelative(8.67f, -4f)
                lineToRelative(-0.42f, 1f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(8.67f)
                close()
                moveToRelative(-0.67f, 6.01f)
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
        return _TextColumnOneWideLightning20!!
    }

@Suppress("ObjectPropertyName")
private var _TextColumnOneWideLightning20: ImageVector? = null
