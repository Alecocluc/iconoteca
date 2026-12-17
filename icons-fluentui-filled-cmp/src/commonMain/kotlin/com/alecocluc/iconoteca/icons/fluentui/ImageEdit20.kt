package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageEdit20: ImageVector
    get() {
        if (_ImageEdit20 != null) {
            return _ImageEdit20!!
        }
        _ImageEdit20 = ImageVector.Builder(
            name = "ImageEdit20",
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
                verticalLineToRelative(3f)
                curveToRelative(-0.7f, 0.03f, -1.37f, 0.31f, -1.9f, 0.84f)
                lineToRelative(-2.3f, 2.3f)
                lineToRelative(-1.75f, -1.7f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.1f, 0f)
                lineToRelative(-5.4f, 5.3f)
                curveTo(3.22f, 15.24f, 3f, 14.64f, 3f, 14f)
                verticalLineTo(6f)
                close()
                moveToRelative(9.5f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveToRelative(-2.23f, 5.67f)
                lineToRelative(1.82f, -1.81f)
                lineToRelative(-1.74f, -1.71f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-5.38f, 5.3f)
                curveToRelative(0.48f, 0.34f, 1.08f, 0.55f, 1.73f, 0.55f)
                horizontalLineToRelative(3.22f)
                lineToRelative(0.21f, -0.85f)
                arcToRelative(3.2f, 3.2f, 0f, false, true, 0.84f, -1.48f)
                close()
                moveToRelative(0.7f, 0.7f)
                lineToRelative(4.84f, -4.82f)
                arcToRelative(1.87f, 1.87f, 0f, true, true, 2.64f, 2.64f)
                lineToRelative(-4.83f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -1.02f, 0.58f)
                lineToRelative(-1.5f, 0.37f)
                arcToRelative(0.89f, 0.89f, 0f, false, true, -1.07f, -1.08f)
                lineToRelative(0.37f, -1.5f)
                curveToRelative(0.1f, -0.38f, 0.3f, -0.73f, 0.58f, -1.01f)
                close()
            }
        }.build()
        return _ImageEdit20!!
    }

@Suppress("ObjectPropertyName")
private var _ImageEdit20: ImageVector? = null
