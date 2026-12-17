package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Braces16: ImageVector
    get() {
        if (_Braces16 != null) {
            return _Braces16!!
        }
        _Braces16 = ImageVector.Builder(
            name = "Braces16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.53f, 0f, 0.8f, -0.09f, 1f)
                curveToRelative(-0.06f, 0.16f, -0.2f, 0.33f, -0.63f, 0.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.9f)
                curveToRelative(0.44f, 0.22f, 0.57f, 0.4f, 0.63f, 0.55f)
                curveToRelative(0.08f, 0.2f, 0.09f, 0.47f, 0.09f, 1f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(9.94f)
                curveToRelative(0f, -0.45f, 0f, -0.91f, -0.16f, -1.31f)
                curveToRelative(-0.1f, -0.25f, -0.24f, -0.45f, -0.44f, -0.63f)
                curveToRelative(0.2f, -0.18f, 0.34f, -0.38f, 0.44f, -0.63f)
                curveToRelative(0.16f, -0.4f, 0.16f, -0.86f, 0.16f, -1.3f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveToRelative(6f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.53f, 0f, 0.8f, 0.09f, 1f)
                curveToRelative(0.06f, 0.16f, 0.2f, 0.33f, 0.63f, 0.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.9f)
                curveToRelative(-0.44f, 0.22f, -0.57f, 0.4f, -0.63f, 0.55f)
                curveToRelative(-0.08f, 0.2f, -0.09f, 0.47f, -0.09f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(9.94f)
                curveToRelative(0f, -0.45f, 0f, -0.91f, 0.16f, -1.31f)
                curveToRelative(0.1f, -0.25f, 0.24f, -0.45f, 0.44f, -0.63f)
                curveToRelative(-0.2f, -0.18f, -0.34f, -0.38f, -0.44f, -0.63f)
                curveToRelative(-0.16f, -0.4f, -0.16f, -0.86f, -0.16f, -1.3f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
            }
        }.build()
        return _Braces16!!
    }

@Suppress("ObjectPropertyName")
private var _Braces16: ImageVector? = null
