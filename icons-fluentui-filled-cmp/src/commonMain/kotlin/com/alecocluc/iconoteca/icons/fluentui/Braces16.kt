package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Braces16: ImageVector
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
                moveTo(4.75f, 2f)
                curveTo(3.51f, 2f, 2.5f, 3f, 2.5f, 4.25f)
                verticalLineTo(6f)
                curveToRelative(0f, 0.55f, -0.01f, 0.76f, -0.07f, 0.9f)
                curveToRelative(-0.03f, 0.09f, -0.1f, 0.22f, -0.52f, 0.43f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.34f)
                curveToRelative(0.41f, 0.2f, 0.49f, 0.34f, 0.52f, 0.42f)
                curveToRelative(0.06f, 0.15f, 0.07f, 0.36f, 0.07f, 0.91f)
                verticalLineToRelative(1.75f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(9.93f)
                curveToRelative(0f, -0.44f, 0f, -0.95f, -0.18f, -1.4f)
                arcTo(1.9f, 1.9f, 0f, false, false, 3.5f, 8f)
                curveToRelative(0.13f, -0.16f, 0.24f, -0.33f, 0.32f, -0.53f)
                curveTo(4f, 7.02f, 4f, 6.5f, 4f, 6.07f)
                verticalLineTo(4.26f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveToRelative(6.5f, 0f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineTo(6f)
                curveToRelative(0f, 0.55f, 0.01f, 0.76f, 0.07f, 0.9f)
                curveToRelative(0.03f, 0.09f, 0.1f, 0.22f, 0.52f, 0.43f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.34f)
                curveToRelative(-0.41f, 0.2f, -0.49f, 0.34f, -0.52f, 0.42f)
                curveToRelative(-0.06f, 0.15f, -0.07f, 0.36f, -0.07f, 0.91f)
                verticalLineToRelative(1.75f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(9.93f)
                curveToRelative(0f, -0.44f, 0f, -0.95f, 0.18f, -1.4f)
                curveToRelative(0.08f, -0.2f, 0.19f, -0.37f, 0.32f, -0.53f)
                arcToRelative(1.9f, 1.9f, 0f, false, true, -0.32f, -0.53f)
                arcToRelative(3.73f, 3.73f, 0f, false, true, -0.18f, -1.4f)
                verticalLineTo(4.26f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
            }
        }.build()
        return _Braces16!!
    }

@Suppress("ObjectPropertyName")
private var _Braces16: ImageVector? = null
