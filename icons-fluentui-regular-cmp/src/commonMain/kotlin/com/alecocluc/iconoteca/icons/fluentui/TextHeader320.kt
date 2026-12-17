package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextHeader320: ImageVector
    get() {
        if (_TextHeader320 != null) {
            return _TextHeader320!!
        }
        _TextHeader320 = ImageVector.Builder(
            name = "TextHeader320",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 3.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 1.8f, 6.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -1.8f, 6.5f)
                curveToRelative(-1.4f, 0f, -2.8f, -0.83f, -3.37f, -2.08f)
                lineToRelative(-0.1f, -0.25f)
                lineToRelative(-0.03f, -0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.93f, -0.33f)
                lineToRelative(0.04f, 0.1f)
                lineToRelative(0.07f, 0.17f)
                curveToRelative(0.4f, 0.85f, 1.4f, 1.49f, 2.46f, 1.49f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0.25f, -4.99f)
                lineToRelative(-0.25f, -0.01f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(1f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                curveToRelative(-1.05f, 0f, -2.06f, 0.64f, -2.46f, 1.5f)
                lineToRelative(-0.07f, 0.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.94f, -0.34f)
                lineToRelative(0.1f, -0.25f)
                arcTo(3.77f, 3.77f, 0f, false, true, 14.5f, 3.5f)
                close()
                moveToRelative(-5f, 0.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(10f)
                horizontalLineTo(3f)
                verticalLineToRelative(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineTo(9f)
                horizontalLineToRelative(6f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _TextHeader320!!
    }

@Suppress("ObjectPropertyName")
private var _TextHeader320: ImageVector? = null
