package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageSearch20: ImageVector
    get() {
        if (_ImageSearch20 != null) {
            return _ImageSearch20!!
        }
        _ImageSearch20 = ImageVector.Builder(
            name = "ImageSearch20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(2.76f)
                curveToRelative(0.3f, -0.2f, 0.64f, -0.38f, 1f, -0.5f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.37f, -0.1f, 0.72f, -0.28f, 1.02f)
                lineToRelative(-4.67f, -4.59f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.7f, -0.28f)
                curveToRelative(0.16f, 0.29f, 0.3f, 0.6f, 0.41f, 0.91f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.59f, 0.09f)
                lineToRelative(4.66f, 4.58f)
                arcTo(2f, 2f, 0f, false, true, 14f, 16f)
                horizontalLineToRelative(-2.88f)
                lineToRelative(0.44f, 0.44f)
                curveToRelative(0.16f, 0.16f, 0.28f, 0.36f, 0.35f, 0.56f)
                horizontalLineTo(14f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                close()
                moveToRelative(6.5f, 6f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
                moveToRelative(-4.2f, 6.6f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(2.55f, 2.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(8.3f, 14.6f)
                close()
                moveToRelative(-2.8f, 0.4f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
            }
        }.build()
        return _ImageSearch20!!
    }

@Suppress("ObjectPropertyName")
private var _ImageSearch20: ImageVector? = null
