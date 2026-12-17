package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextHeader224: ImageVector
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
                moveTo(10.75f, 5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(12.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(12.5f)
                horizontalLineTo(3.5f)
                verticalLineToRelative(5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(11f)
                horizontalLineTo(10f)
                verticalLineTo(5.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(7f, -0.5f)
                curveTo(20.1f, 4.5f, 22f, 6.4f, 22f, 8.75f)
                curveToRelative(0f, 1.3f, -0.55f, 2.3f, -1.29f, 3.12f)
                curveToRelative(-0.72f, 0.79f, -1.67f, 1.44f, -2.52f, 2.05f)
                curveToRelative(-1.56f, 1.11f, -2.8f, 2.09f, -3.11f, 3.58f)
                horizontalLineToRelative(6.17f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                curveToRelative(0f, -2.81f, 2.11f, -4.33f, 3.81f, -5.55f)
                curveToRelative(0.9f, -0.64f, 1.7f, -1.2f, 2.3f, -1.85f)
                arcToRelative(3f, 3f, 0f, false, false, 0.89f, -2.1f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -5.47f, -0.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.49f, -0.2f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 4.21f, -3.65f)
                close()
            }
        }.build()
        return _TextHeader224!!
    }

@Suppress("ObjectPropertyName")
private var _TextHeader224: ImageVector? = null
