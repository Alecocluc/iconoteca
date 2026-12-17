package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle016: ImageVector
    get() {
        if (_NumberCircle016 != null) {
            return _NumberCircle016!!
        }
        _NumberCircle016 = ImageVector.Builder(
            name = "NumberCircle016",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 8f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, 0f)
                arcTo(6f, 6f, 0f, false, true, 2f, 8f)
                close()
                moveToRelative(6f, -7f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, 14f)
                arcTo(7f, 7f, 0f, false, false, 8f, 1f)
                close()
                moveTo(6.5f, 8f)
                curveToRelative(0f, -0.8f, 0.12f, -1.44f, 0.37f, -1.87f)
                curveToRelative(0.23f, -0.4f, 0.56f, -0.63f, 1.13f, -0.63f)
                curveToRelative(0.57f, 0f, 0.9f, 0.23f, 1.13f, 0.63f)
                curveToRelative(0.25f, 0.43f, 0.37f, 1.08f, 0.37f, 1.87f)
                curveToRelative(0f, 0.8f, -0.12f, 1.44f, -0.37f, 1.87f)
                curveToRelative(-0.23f, 0.4f, -0.56f, 0.63f, -1.13f, 0.63f)
                curveToRelative(-0.57f, 0f, -0.9f, -0.23f, -1.13f, -0.63f)
                arcTo(3.87f, 3.87f, 0f, false, true, 6.5f, 8f)
                close()
                moveTo(8f, 4.5f)
                curveToRelative(-0.93f, 0f, -1.6f, 0.44f, -2f, 1.13f)
                curveToRelative(-0.37f, 0.65f, -0.5f, 1.5f, -0.5f, 2.37f)
                curveToRelative(0f, 0.86f, 0.13f, 1.72f, 0.5f, 2.37f)
                curveToRelative(0.4f, 0.7f, 1.07f, 1.13f, 2f, 1.13f)
                curveToRelative(0.93f, 0f, 1.6f, -0.44f, 2f, -1.13f)
                curveToRelative(0.37f, -0.65f, 0.5f, -1.5f, 0.5f, -2.37f)
                curveToRelative(0f, -0.86f, -0.13f, -1.72f, -0.5f, -2.37f)
                arcTo(2.18f, 2.18f, 0f, false, false, 8f, 4.5f)
                close()
            }
        }.build()
        return _NumberCircle016!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle016: ImageVector? = null
