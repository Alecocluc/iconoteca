package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle948: ImageVector
    get() {
        if (_NumberCircle948 != null) {
            return _NumberCircle948!!
        }
        _NumberCircle948 = ImageVector.Builder(
            name = "NumberCircle948",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 41.5f)
                arcToRelative(17.5f, 17.5f, 0f, true, false, 0f, -35f)
                arcToRelative(17.5f, 17.5f, 0f, false, false, 0f, 35f)
                close()
                moveTo(44f, 24f)
                arcToRelative(20f, 20f, 0f, true, true, -40f, 0f)
                arcToRelative(20f, 20f, 0f, false, true, 40f, 0f)
                close()
                moveToRelative(-20f, 0.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -4.5f, -4.5f)
                curveToRelative(0f, 1.3f, 0.44f, 2.42f, 1.18f, 3.2f)
                curveToRelative(0.74f, 0.78f, 1.84f, 1.3f, 3.32f, 1.3f)
                close()
                moveTo(24f, 13f)
                curveToRelative(2.2f, 0f, 4.27f, 0.83f, 5.76f, 2.73f)
                curveTo(31.2f, 17.59f, 32f, 20.34f, 32f, 24f)
                curveToRelative(0f, 2.87f, -0.66f, 5.56f, -1.99f, 7.58f)
                arcTo(7.06f, 7.06f, 0f, false, true, 24f, 35f)
                arcToRelative(6.97f, 6.97f, 0f, false, true, -5.73f, -3.01f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.01f, -1.48f)
                curveToRelative(0.95f, 1.28f, 2.2f, 1.99f, 3.72f, 1.99f)
                curveToRelative(1.63f, 0f, 2.95f, -0.81f, 3.92f, -2.3f)
                curveToRelative(0.95f, -1.43f, 1.53f, -3.49f, 1.58f, -5.86f)
                arcTo(6.99f, 6.99f, 0f, false, true, 24f, 27f)
                arcToRelative(6.9f, 6.9f, 0f, false, true, -5.13f, -2.07f)
                arcTo(7.08f, 7.08f, 0f, false, true, 17f, 20f)
                arcToRelative(7f, 7f, 0f, false, true, 7f, -7f)
                close()
            }
        }.build()
        return _NumberCircle948!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle948: ImageVector? = null
