package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextColumnOneWideLightning24: ImageVector
    get() {
        if (_TextColumnOneWideLightning24 != null) {
            return _TextColumnOneWideLightning24!!
        }
        _TextColumnOneWideLightning24 = ImageVector.Builder(
            name = "TextColumnOneWideLightning24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.75f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(16.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(3.75f)
                close()
                moveToRelative(0f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(9.95f)
                curveToRelative(0.28f, -0.31f, 0.68f, -0.5f, 1.12f, -0.5f)
                horizontalLineToRelative(6.14f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.7f, -1f)
                horizontalLineTo(3.74f)
                close()
                moveToRelative(8.7f, 4f)
                lineToRelative(-0.71f, 1.5f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(8.7f)
                close()
                moveToRelative(-1.9f, 4f)
                lineToRelative(-0.4f, 0.86f)
                curveToRelative(-0.1f, 0.2f, -0.15f, 0.43f, -0.15f, 0.64f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(6.8f)
                close()
                moveToRelative(4.26f, -6f)
                horizontalLineToRelative(6.32f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.44f, 0.75f)
                lineToRelative(-1.83f, 3.27f)
                horizontalLineToRelative(1.51f)
                curveToRelative(0.64f, 0f, 0.99f, 0.75f, 0.57f, 1.24f)
                lineToRelative(-6.4f, 7.48f)
                curveToRelative(-0.53f, 0.61f, -1.5f, 0.05f, -1.25f, -0.7f)
                lineToRelative(1.32f, -4f)
                horizontalLineTo(11.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.45f, -0.73f)
                lineToRelative(3.31f, -7.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.45f, -0.29f)
                close()
            }
        }.build()
        return _TextColumnOneWideLightning24!!
    }

@Suppress("ObjectPropertyName")
private var _TextColumnOneWideLightning24: ImageVector? = null
