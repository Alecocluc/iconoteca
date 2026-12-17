package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextHeader120: ImageVector
    get() {
        if (_TextHeader120 != null) {
            return _TextHeader120!!
        }
        _TextHeader120 = ImageVector.Builder(
            name = "TextHeader120",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.55f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.45f, 0.5f)
                verticalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(6.73f)
                arcToRelative(8.58f, 8.58f, 0f, false, true, -2.22f, 2.19f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.56f, -0.84f)
                arcToRelative(6.76f, 6.76f, 0f, false, false, 2.83f, -3.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, -0.28f)
                close()
                moveTo(2.5f, 4f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(6f)
                verticalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                verticalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(10f)
                horizontalLineTo(3f)
                verticalLineToRelative(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-11f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _TextHeader120!!
    }

@Suppress("ObjectPropertyName")
private var _TextHeader120: ImageVector? = null
