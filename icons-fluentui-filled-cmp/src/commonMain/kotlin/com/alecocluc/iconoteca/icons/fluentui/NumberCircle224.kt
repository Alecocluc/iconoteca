package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NumberCircle224: ImageVector
    get() {
        if (_NumberCircle224 != null) {
            return _NumberCircle224!!
        }
        _NumberCircle224 = ImageVector.Builder(
            name = "NumberCircle224",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 12f)
                arcToRelative(10f, 10f, 0f, true, true, -20f, 0f)
                arcToRelative(10f, 10f, 0f, false, true, 20f, 0f)
                close()
                moveTo(10.35f, 8.95f)
                arcToRelative(1.07f, 1.07f, 0f, false, true, 0.11f, -0.13f)
                curveToRelative(0.1f, -0.09f, 0.22f, -0.21f, 0.4f, -0.34f)
                curveToRelative(0.34f, -0.25f, 0.82f, -0.48f, 1.39f, -0.48f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                curveToRelative(0f, 0.53f, -0.2f, 0.86f, -0.53f, 1.16f)
                curveToRelative(-0.32f, 0.28f, -0.72f, 0.5f, -1.24f, 0.78f)
                lineToRelative(-0.34f, 0.18f)
                arcToRelative(6.4f, 6.4f, 0f, false, false, -1.94f, 1.48f)
                arcToRelative(4.38f, 4.38f, 0f, false, false, -0.95f, 2.9f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.18f)
                curveToRelative(0.1f, -0.52f, 0.3f, -0.9f, 0.54f, -1.2f)
                curveToRelative(0.37f, -0.45f, 0.88f, -0.77f, 1.5f, -1.11f)
                lineToRelative(0.29f, -0.16f)
                curveToRelative(0.51f, -0.27f, 1.1f, -0.6f, 1.57f, -1f)
                arcToRelative(2.9f, 2.9f, 0f, false, false, 1.03f, -2.28f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                curveToRelative(-0.99f, 0f, -1.76f, 0.4f, -2.28f, 0.77f)
                arcToRelative(4.46f, 4.46f, 0f, false, false, -0.82f, 0.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.2f, 0.9f)
                close()
                moveToRelative(0f, 0f)
                close()
            }
        }.build()
        return _NumberCircle224!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle224: ImageVector? = null
