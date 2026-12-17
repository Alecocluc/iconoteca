package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NumberCircle120: ImageVector
    get() {
        if (_NumberCircle120 != null) {
            return _NumberCircle120!!
        }
        _NumberCircle120 = ImageVector.Builder(
            name = "NumberCircle120",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 18f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, -16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveToRelative(1f, -11.5f)
                verticalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(8.48f)
                curveToRelative(-0.38f, 0.48f, -0.82f, 0.92f, -1.22f, 1.19f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.56f, -0.84f)
                curveToRelative(0.32f, -0.2f, 0.71f, -0.6f, 1.07f, -1.07f)
                curveToRelative(0.35f, -0.47f, 0.62f, -0.97f, 0.73f, -1.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.98f, 0.12f)
                close()
            }
        }.build()
        return _NumberCircle120!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle120: ImageVector? = null
