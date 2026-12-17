package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WindowShield20: ImageVector
    get() {
        if (_WindowShield20 != null) {
            return _WindowShield20!!
        }
        _WindowShield20 = ImageVector.Builder(
            name = "WindowShield20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(3.5f)
                arcToRelative(4.31f, 4.31f, 0f, false, true, -1f, -0.65f)
                verticalLineTo(7f)
                horizontalLineTo(4f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4.58f)
                curveToRelative(0.19f, 0.37f, 0.41f, 0.7f, 0.66f, 1f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(6f)
                close()
                moveToRelative(11.88f, 3.16f)
                curveToRelative(0.5f, 0.53f, 1.48f, 1.38f, 2.68f, 1.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.44f, 0.48f)
                verticalLineToRelative(2.33f)
                curveToRelative(0f, 3.12f, -2.78f, 4.25f, -3.39f, 4.46f)
                arcToRelative(0.34f, 0.34f, 0f, false, true, -0.22f, 0f)
                curveToRelative(-0.6f, -0.2f, -3.39f, -1.34f, -3.39f, -4.46f)
                verticalLineToRelative(-2.33f)
                curveToRelative(0f, -0.24f, 0.2f, -0.44f, 0.44f, -0.48f)
                arcToRelative(4.95f, 4.95f, 0f, false, false, 2.68f, -1.55f)
                curveToRelative(0.2f, -0.21f, 0.56f, -0.21f, 0.76f, 0f)
                close()
            }
        }.build()
        return _WindowShield20!!
    }

@Suppress("ObjectPropertyName")
private var _WindowShield20: ImageVector? = null
