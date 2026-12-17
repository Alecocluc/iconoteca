package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextColumnOneWideLightning20: ImageVector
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
                moveTo(3f, 5.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(12.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(3.75f)
                arcTo(0.75f, 0.75f, 0f, false, true, 3f, 5.75f)
                close()
                moveToRelative(0f, 3f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(12.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(3.75f)
                arcTo(0.75f, 0.75f, 0f, false, true, 3f, 8.75f)
                close()
                moveTo(3.75f, 11f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(7.8f)
                lineToRelative(0.62f, -1.5f)
                horizontalLineTo(3.75f)
                close()
                moveToRelative(7.17f, 3f)
                lineToRelative(-0.63f, 1.5f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(7.17f)
                close()
                moveToRelative(0.58f, 3.01f)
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
