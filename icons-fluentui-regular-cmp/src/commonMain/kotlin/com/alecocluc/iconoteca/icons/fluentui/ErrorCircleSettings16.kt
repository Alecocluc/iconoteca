package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ErrorCircleSettings16: ImageVector
    get() {
        if (_ErrorCircleSettings16 != null) {
            return _ErrorCircleSettings16!!
        }
        _ErrorCircleSettings16 = ImageVector.Builder(
            name = "ErrorCircleSettings16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.25f, 9.23f)
                arcToRelative(2f, 2f, 0f, false, false, 2.56f, 0.02f)
                curveToRelative(0.3f, 0.13f, 0.59f, 0.3f, 0.84f, 0.49f)
                arcToRelative(2f, 2f, 0f, false, false, 1.3f, 2.2f)
                arcToRelative(3.53f, 3.53f, 0f, false, true, 0.03f, 0.92f)
                horizontalLineToRelative(-0.03f)
                arcToRelative(2f, 2f, 0f, false, false, -1.4f, 2.44f)
                verticalLineToRelative(0.04f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -0.8f, 0.43f)
                arcToRelative(2f, 2f, 0f, false, false, -2.56f, -0.03f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -0.84f, -0.48f)
                arcToRelative(2f, 2f, 0f, false, false, -1.3f, -2.2f)
                arcToRelative(3.52f, 3.52f, 0f, false, true, -0.03f, -0.92f)
                horizontalLineToRelative(0.03f)
                arcToRelative(2f, 2f, 0f, false, false, 1.4f, -2.44f)
                verticalLineToRelative(-0.04f)
                curveToRelative(0.25f, -0.18f, 0.52f, -0.32f, 0.8f, -0.43f)
                close()
                moveTo(7f, 0f)
                arcToRelative(7f, 7f, 0f, false, true, 6.9f, 8.22f)
                curveToRelative(-0.32f, -0.1f, -0.65f, -0.17f, -0.99f, -0.2f)
                arcToRelative(6f, 6f, 0f, true, false, -4.9f, 4.9f)
                curveToRelative(0.04f, 0.33f, 0.1f, 0.66f, 0.21f, 0.97f)
                arcTo(7f, 7f, 0f, true, true, 7f, 0f)
                close()
                moveToRelative(5.5f, 11.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveTo(7f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 7f, 9f)
                close()
                moveToRelative(0f, -5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.41f)
                verticalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0.09f)
                verticalLineTo(4f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _ErrorCircleSettings16!!
    }

@Suppress("ObjectPropertyName")
private var _ErrorCircleSettings16: ImageVector? = null
