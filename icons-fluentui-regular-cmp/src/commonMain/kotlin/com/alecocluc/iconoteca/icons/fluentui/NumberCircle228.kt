package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle228: ImageVector
    get() {
        if (_NumberCircle228 != null) {
            return _NumberCircle228!!
        }
        _NumberCircle228 = ImageVector.Builder(
            name = "NumberCircle228",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 14f)
                arcToRelative(10.5f, 10.5f, 0f, true, true, 21f, 0f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, -21f, 0f)
                close()
                moveTo(14f, 2f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(-3.7f, 7.98f)
                curveToRelative(0.33f, 0.24f, 0.8f, 0.18f, 1.05f, -0.15f)
                arcToRelative(1.74f, 1.74f, 0f, false, true, 0.17f, -0.19f)
                curveToRelative(0.12f, -0.13f, 0.3f, -0.3f, 0.54f, -0.47f)
                arcTo(3.3f, 3.3f, 0f, false, true, 14f, 8.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                curveToRelative(0f, 0.77f, -0.29f, 1.24f, -0.75f, 1.63f)
                curveToRelative(-0.44f, 0.37f, -0.99f, 0.65f, -1.66f, 1f)
                lineToRelative(-0.44f, 0.22f)
                curveToRelative(-0.82f, 0.43f, -1.75f, 0.96f, -2.46f, 1.8f)
                arcToRelative(5.35f, 5.35f, 0f, false, false, -1.19f, 3.6f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-5.7f)
                curveToRelative(0.1f, -0.84f, 0.4f, -1.43f, 0.79f, -1.88f)
                curveToRelative(0.5f, -0.6f, 1.2f, -1.02f, 2f, -1.44f)
                lineToRelative(0.38f, -0.2f)
                curveToRelative(0.67f, -0.33f, 1.42f, -0.71f, 2f, -1.2f)
                arcTo(3.46f, 3.46f, 0f, false, false, 18f, 11f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                arcToRelative(4.8f, 4.8f, 0f, false, false, -2.83f, 0.96f)
                arcToRelative(5.58f, 5.58f, 0f, false, false, -1.02f, 0.96f)
                curveToRelative(-0.25f, 0.34f, -0.18f, 0.8f, 0.15f, 1.06f)
                close()
            }
        }.build()
        return _NumberCircle228!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle228: ImageVector? = null
