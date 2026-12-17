package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BoxSearch24: ImageVector
    get() {
        if (_BoxSearch24 != null) {
            return _BoxSearch24!!
        }
        _BoxSearch24 = ImageVector.Builder(
            name = "BoxSearch24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.4f, 2.51f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -2.8f, 0f)
                lineTo(3.1f, 5.55f)
                curveToRelative(-0.67f, 0.27f, -1.1f, 0.91f, -1.1f, 1.62f)
                verticalLineToRelative(4.43f)
                curveToRelative(0.47f, -0.24f, 0.97f, -0.41f, 1.5f, -0.5f)
                verticalLineTo(7.74f)
                lineToRelative(7.75f, 3.01f)
                verticalLineToRelative(10.02f)
                lineToRelative(0.24f, 0.23f)
                curveToRelative(0.21f, 0.22f, 0.36f, 0.48f, 0.44f, 0.75f)
                curveToRelative(0.5f, 0.01f, 1f, -0.08f, 1.48f, -0.27f)
                lineToRelative(7.5f, -3.04f)
                curveToRelative(0.66f, -0.27f, 1.09f, -0.91f, 1.09f, -1.62f)
                verticalLineTo(7.17f)
                curveToRelative(0f, -0.7f, -0.43f, -1.35f, -1.1f, -1.62f)
                lineToRelative(-7.5f, -3.04f)
                close()
                moveToRelative(-2.25f, 1.4f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 1.7f, 0f)
                lineToRelative(6.59f, 2.66f)
                lineToRelative(-2.67f, 1.04f)
                lineToRelative(-7.53f, -2.93f)
                lineToRelative(1.91f, -0.78f)
                close()
                moveTo(7.21f, 5.5f)
                lineToRelative(7.48f, 2.9f)
                lineTo(12f, 9.46f)
                lineTo(4.6f, 6.56f)
                lineTo(7.21f, 5.5f)
                close()
                moveToRelative(13.13f, 11.56f)
                lineToRelative(-7.5f, 3.04f)
                lineToRelative(-0.09f, 0.03f)
                verticalLineToRelative(-9.37f)
                lineToRelative(7.75f, -2.99f)
                verticalLineToRelative(9.06f)
                curveToRelative(0f, 0.1f, -0.06f, 0.19f, -0.16f, 0.23f)
                close()
                moveTo(4.5f, 21f)
                curveToRelative(0.97f, 0f, 1.87f, -0.3f, 2.6f, -0.83f)
                lineToRelative(2.62f, 2.61f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-2.61f, -2.61f)
                arcTo(4.5f, 4.5f, 0f, true, false, 4.5f, 21f)
                close()
                moveToRelative(0f, -1.5f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, 6f)
                close()
            }
        }.build()
        return _BoxSearch24!!
    }

@Suppress("ObjectPropertyName")
private var _BoxSearch24: ImageVector? = null
