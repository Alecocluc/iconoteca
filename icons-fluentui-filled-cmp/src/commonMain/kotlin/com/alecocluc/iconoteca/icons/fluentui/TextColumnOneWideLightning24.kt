package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextColumnOneWideLightning24: ImageVector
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
                moveTo(4f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(16f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(0f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(9.4f)
                lineToRelative(0.06f, -0.14f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.36f, -0.86f)
                horizontalLineTo(21f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(4f)
                close()
                moveToRelative(0f, 4f)
                horizontalLineToRelative(8.45f)
                lineToRelative(-0.95f, 2f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                close()
                moveToRelative(0f, 4f)
                horizontalLineToRelative(6.55f)
                lineToRelative(-0.4f, 0.86f)
                curveToRelative(-0.19f, 0.38f, -0.19f, 0.79f, -0.06f, 1.14f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                close()
                moveToRelative(10.81f, -6f)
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
