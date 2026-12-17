package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowForwardDownLightning20: ImageVector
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
                moveTo(13.43f, 4.75f)
                lineTo(15.7f, 7f)
                horizontalLineToRelative(-3.95f)
                curveToRelative(-2.8f, -0.1f, -4.49f, -1.62f, -4.49f, -3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(0.21f)
                curveTo(5.87f, 6.42f, 8.35f, 8.5f, 12f, 8.5f)
                horizontalLineToRelative(3.69f)
                lineToRelative(-2.26f, 2.26f)
                lineToRelative(-0.07f, 0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.14f, 0.98f)
                lineToRelative(3.53f, -3.54f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.09f, -0.1f)
                lineToRelative(0.03f, -0.06f)
                lineToRelative(0.05f, -0.1f)
                lineToRelative(0.03f, -0.1f)
                lineToRelative(0.02f, -0.1f)
                verticalLineTo(7.68f)
                lineToRelative(-0.01f, -0.06f)
                lineToRelative(-0.02f, -0.07f)
                lineToRelative(-0.03f, -0.09f)
                lineToRelative(-0.05f, -0.1f)
                lineToRelative(-0.04f, -0.05f)
                lineToRelative(-0.07f, -0.08f)
                lineToRelative(-3.53f, -3.54f)
                lineToRelative(-0.09f, -0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.98f, 1.14f)
                close()
                moveTo(2.5f, 16f)
                horizontalLineToRelative(1.75f)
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
