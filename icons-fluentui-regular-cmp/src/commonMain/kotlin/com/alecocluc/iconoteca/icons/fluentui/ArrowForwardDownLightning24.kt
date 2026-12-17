package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowForwardDownLightning24: ImageVector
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
                moveToRelative(19.59f, 9.5f)
                lineToRelative(-2.97f, -2.96f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -1.14f)
                lineToRelative(0.08f, 0.08f)
                lineToRelative(4.25f, 4.24f)
                curveToRelative(0.26f, 0.27f, 0.29f, 0.68f, 0.07f, 0.98f)
                lineToRelative(-0.07f, 0.08f)
                lineToRelative(-4.25f, 4.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.13f, -0.97f)
                lineToRelative(0.07f, -0.09f)
                lineTo(19.6f, 11f)
                horizontalLineToRelative(-5.7f)
                arcToRelative(7.75f, 7.75f, 0f, false, true, -7.74f, -7.5f)
                verticalLineToRelative(-0.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.5f, 0f)
                arcToRelative(6.25f, 6.25f, 0f, false, false, 6.02f, 6.25f)
                horizontalLineTo(19.59f)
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
