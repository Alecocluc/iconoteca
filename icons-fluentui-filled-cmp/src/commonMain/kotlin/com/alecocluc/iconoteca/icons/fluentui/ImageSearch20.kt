package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageSearch20: ImageVector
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
                moveTo(12.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveTo(3f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.65f, -0.2f, 1.25f, -0.56f, 1.74f)
                lineToRelative(-5.39f, -5.3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.7f, -0.28f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3f, 8.76f)
                verticalLineTo(6f)
                close()
                moveToRelative(9.5f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveToRelative(-0.59f, 8f)
                horizontalLineTo(14f)
                curveToRelative(0.65f, 0f, 1.24f, -0.2f, 1.73f, -0.55f)
                lineToRelative(-5.38f, -5.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.58f, -0.09f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.2f, 3.38f)
                lineToRelative(2f, 2f)
                curveToRelative(0.15f, 0.16f, 0.27f, 0.36f, 0.34f, 0.56f)
                close()
                moveToRelative(-3.6f, -2.4f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(2.54f, 2.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(8.3f, 14.6f)
                close()
                moveTo(5.5f, 15f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
            }
        }.build()
        return _ImageSearch20!!
    }

@Suppress("ObjectPropertyName")
private var _ImageSearch20: ImageVector? = null
