package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowForwardDownLightning24: ImageVector
    get() {
        if (_ArrowForwardDownLightning24 != null) {
            return _ArrowForwardDownLightning24!!
        }
        _ArrowForwardDownLightning24 = ImageVector.Builder(
            name = "ArrowForwardDownLightning24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.3f, 5.7f)
                arcToRelative(1f, 1f, 0f, false, true, 1.41f, -1.4f)
                lineToRelative(5f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.41f)
                lineToRelative(-5f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.41f, -1.42f)
                lineTo(19.59f, 11f)
                horizontalLineTo(13f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -7.75f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 5.78f, 6f)
                horizontalLineToRelative(6.81f)
                lineToRelative(-3.3f, -3.3f)
                close()
                moveTo(5.32f, 12f)
                horizontalLineToRelative(4.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.43f, 0.75f)
                lineTo(8.75f, 16f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.64f, 0f, 0.99f, 0.76f, 0.56f, 1.24f)
                lineToRelative(-4.82f, 5.51f)
                curveToRelative(-0.5f, 0.58f, -1.45f, 0.09f, -1.26f, -0.66f)
                lineTo(5.5f, 19f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.45f, -0.71f)
                lineToRelative(2.82f, -6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.45f, -0.29f)
                close()
            }
        }.build()
        return _ArrowForwardDownLightning24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowForwardDownLightning24: ImageVector? = null
