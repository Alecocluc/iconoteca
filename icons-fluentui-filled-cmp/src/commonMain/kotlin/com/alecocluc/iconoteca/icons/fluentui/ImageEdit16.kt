package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageEdit16: ImageVector
    get() {
        if (_ImageEdit16 != null) {
            return _ImageEdit16!!
        }
        _ImageEdit16 = ImageVector.Builder(
            name = "ImageEdit16",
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
                curveToRelative(0f, 0.5f, 0.15f, 0.98f, 0.41f, 1.38f)
                lineTo(6.8f, 8.49f)
                arcToRelative(1.7f, 1.7f, 0f, false, true, 2.4f, 0f)
                lineToRelative(0.34f, 0.34f)
                lineToRelative(2.09f, -2.08f)
                arcToRelative(2.56f, 2.56f, 0f, false, true, 2.37f, -0.7f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(7f, 3.5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveTo(13.26f, 7f)
                curveToRelative(-0.34f, 0.05f, -0.66f, 0.2f, -0.92f, 0.45f)
                lineToRelative(-4.3f, 4.3f)
                curveToRelative(-0.35f, 0.35f, -0.6f, 0.8f, -0.72f, 1.28f)
                lineToRelative(-0.3f, 1.21f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, 0.73f, 0.74f)
                lineToRelative(1.22f, -0.3f)
                curveToRelative(0.48f, -0.12f, 0.93f, -0.38f, 1.29f, -0.73f)
                lineToRelative(4.28f, -4.29f)
                arcToRelative(1.56f, 1.56f, 0f, false, false, -1.28f, -2.65f)
                close()
                moveTo(8.83f, 9.55f)
                lineToRelative(-1.49f, 1.5f)
                arcToRelative(3.78f, 3.78f, 0f, false, false, -1f, 1.75f)
                lineToRelative(-0.3f, 1.2f)
                horizontalLineTo(4.5f)
                curveToRelative(-0.51f, 0f, -0.98f, -0.14f, -1.38f, -0.4f)
                lineTo(7.5f, 9.2f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, 1f, 0f)
                lineToRelative(0.33f, 0.34f)
                close()
            }
        }.build()
        return _ImageEdit16!!
    }

@Suppress("ObjectPropertyName")
private var _ImageEdit16: ImageVector? = null
