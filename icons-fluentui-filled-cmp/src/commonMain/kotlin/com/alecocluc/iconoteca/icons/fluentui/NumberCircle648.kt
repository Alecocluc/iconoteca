package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NumberCircle648: ImageVector
    get() {
        if (_NumberCircle648 != null) {
            return _NumberCircle648!!
        }
        _NumberCircle648 = ImageVector.Builder(
            name = "NumberCircle648",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(44f, 24f)
                arcToRelative(20f, 20f, 0f, true, true, -40f, 0f)
                arcToRelative(20f, 20f, 0f, false, true, 40f, 0f)
                close()
                moveToRelative(-20f, -0.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 4.5f, 4.5f)
                curveToRelative(0f, -1.3f, -0.44f, -2.42f, -1.18f, -3.2f)
                arcTo(4.42f, 4.42f, 0f, false, false, 24f, 23.5f)
                close()
                moveTo(24f, 35f)
                arcToRelative(7f, 7f, 0f, false, false, 7f, -7f)
                curveToRelative(0f, -1.87f, -0.64f, -3.63f, -1.87f, -4.93f)
                arcTo(6.9f, 6.9f, 0f, false, false, 24f, 21f)
                arcToRelative(6.99f, 6.99f, 0f, false, false, -5.5f, 2.66f)
                curveToRelative(0.05f, -2.37f, 0.63f, -4.43f, 1.58f, -5.87f)
                curveToRelative(0.97f, -1.48f, 2.29f, -2.29f, 3.92f, -2.29f)
                curveToRelative(1.53f, 0f, 2.77f, 0.71f, 3.72f, 2f)
                arcTo(1.25f, 1.25f, 0f, false, false, 29.73f, 16f)
                arcTo(6.97f, 6.97f, 0f, false, false, 24f, 13f)
                arcToRelative(7.06f, 7.06f, 0f, false, false, -6.01f, 3.42f)
                curveTo(16.66f, 18.44f, 16f, 21.13f, 16f, 24f)
                curveToRelative(0f, 3.66f, 0.79f, 6.4f, 2.24f, 8.27f)
                arcTo(7.06f, 7.06f, 0f, false, false, 24f, 35f)
                close()
            }
        }.build()
        return _NumberCircle648!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle648: ImageVector? = null
