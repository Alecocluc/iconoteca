package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WindowShield16: ImageVector
    get() {
        if (_WindowShield16 != null) {
            return _WindowShield16!!
        }
        _WindowShield16 = ImageVector.Builder(
            name = "WindowShield16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(3.08f)
                curveToRelative(-0.16f, -0.3f, -0.3f, -0.64f, -0.39f, -1f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 11.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(0.85f)
                curveToRelative(0.29f, 0.24f, 0.63f, 0.49f, 1f, 0.66f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(13f, 5f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.5f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(5f)
                close()
                moveToRelative(-1.12f, 2.16f)
                curveToRelative(0.5f, 0.53f, 1.48f, 1.38f, 2.68f, 1.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.44f, 0.48f)
                verticalLineToRelative(2.33f)
                curveToRelative(0f, 3.12f, -2.78f, 4.25f, -3.39f, 4.46f)
                arcToRelative(0.34f, 0.34f, 0f, false, true, -0.22f, 0f)
                curveToRelative(-0.6f, -0.2f, -3.39f, -1.34f, -3.39f, -4.46f)
                verticalLineTo(9.19f)
                curveToRelative(0f, -0.24f, 0.2f, -0.44f, 0.44f, -0.48f)
                arcToRelative(4.95f, 4.95f, 0f, false, false, 2.68f, -1.55f)
                curveToRelative(0.2f, -0.21f, 0.56f, -0.21f, 0.76f, 0f)
                close()
            }
        }.build()
        return _WindowShield16!!
    }

@Suppress("ObjectPropertyName")
private var _WindowShield16: ImageVector? = null
