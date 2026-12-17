package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextHeader224: ImageVector
    get() {
        if (_TextHeader224 != null) {
            return _TextHeader224!!
        }
        _TextHeader224 = ImageVector.Builder(
            name = "TextHeader224",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-5f)
                horizontalLineTo(4f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(6f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(6.75f, -0.5f)
                curveTo(20.1f, 4.5f, 22f, 6.4f, 22f, 8.75f)
                verticalLineToRelative(0.23f)
                arcToRelative(4.61f, 4.61f, 0f, false, true, -1.27f, 2.83f)
                curveToRelative(-0.68f, 0.77f, -1.58f, 1.45f, -2.36f, 2.07f)
                curveToRelative(-1.33f, 1.04f, -2.34f, 1.95f, -2.72f, 3.12f)
                horizontalLineTo(21f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-6.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                curveToRelative(0f, -2.8f, 2.06f, -4.45f, 3.63f, -5.7f)
                curveToRelative(0.85f, -0.66f, 1.57f, -1.21f, 2.1f, -1.82f)
                curveToRelative(0.45f, -0.5f, 0.7f, -0.98f, 0.76f, -1.5f)
                lineToRelative(0.01f, -0.23f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -4.44f, -0.52f)
                arcToRelative(1f, 1f, 0f, false, true, -1.95f, -0.46f)
                lineToRelative(0.05f, -0.17f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 4.09f, -3.1f)
                close()
            }
        }.build()
        return _TextHeader224!!
    }

@Suppress("ObjectPropertyName")
private var _TextHeader224: ImageVector? = null
