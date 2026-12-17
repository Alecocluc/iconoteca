package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowForwardDownLightning20: ImageVector
    get() {
        if (_ArrowForwardDownLightning20 != null) {
            return _ArrowForwardDownLightning20!!
        }
        _ArrowForwardDownLightning20 = ImageVector.Builder(
            name = "ArrowForwardDownLightning20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.61f, 4.32f)
                lineTo(16.3f, 7f)
                horizontalLineToRelative(-4.55f)
                curveTo(8.8f, 6.9f, 7f, 5.27f, 7f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(0.2f)
                curveTo(6.12f, 6.03f, 8.48f, 8f, 12f, 8f)
                horizontalLineToRelative(4.3f)
                lineToRelative(-2.69f, 2.68f)
                lineToRelative(-0.06f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.77f, 0.64f)
                lineToRelative(3.55f, -3.55f)
                lineToRelative(0.05f, -0.07f)
                lineToRelative(0.04f, -0.08f)
                lineToRelative(0.02f, -0.06f)
                lineToRelative(0.02f, -0.09f)
                verticalLineToRelative(-0.06f)
                verticalLineToRelative(0.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.01f, -0.1f)
                verticalLineToRelative(-0.03f)
                lineToRelative(-0.03f, -0.06f)
                lineToRelative(-0.03f, -0.06f)
                lineToRelative(-0.05f, -0.07f)
                lineToRelative(-3.56f, -3.57f)
                lineToRelative(-0.07f, -0.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.64f, 0.77f)
                close()
                moveTo(2.51f, 16f)
                horizontalLineToRelative(1.74f)
                lineToRelative(-0.59f, 2.36f)
                curveToRelative(-0.12f, 0.48f, 0.46f, 0.83f, 0.83f, 0.49f)
                lineToRelative(4.87f, -4.55f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.51f, -1.3f)
                horizontalLineToRelative(-1.1f)
                lineToRelative(0.78f, -2.34f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, -0.66f)
                horizontalLineTo(4.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, 0.3f)
                lineToRelative(-2.08f, 5f)
                curveToRelative(-0.14f, 0.34f, 0.1f, 0.7f, 0.46f, 0.7f)
                close()
            }
        }.build()
        return _ArrowForwardDownLightning20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowForwardDownLightning20: ImageVector? = null
