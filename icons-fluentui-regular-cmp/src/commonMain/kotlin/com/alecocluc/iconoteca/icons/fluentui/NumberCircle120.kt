package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle120: ImageVector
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
                moveTo(11f, 6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.98f, -0.12f)
                curveToRelative(-0.1f, 0.4f, -0.38f, 0.91f, -0.73f, 1.38f)
                curveToRelative(-0.36f, 0.47f, -0.75f, 0.86f, -1.07f, 1.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.56f, 0.84f)
                curveToRelative(0.4f, -0.27f, 0.84f, -0.7f, 1.22f, -1.2f)
                verticalLineToRelative(5.03f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineToRelative(-7f)
                close()
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(-7f, 8f)
                arcToRelative(7f, 7f, 0f, true, true, 14f, 0f)
                arcToRelative(7f, 7f, 0f, false, true, -14f, 0f)
                close()
            }
        }.build()
        return _NumberCircle120!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle120: ImageVector? = null
