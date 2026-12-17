package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle224: ImageVector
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
                moveTo(3.5f, 12f)
                arcToRelative(8.5f, 8.5f, 0f, true, true, 17f, 0f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, -17f, 0f)
                close()
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, -20f)
                close()
                moveToRelative(-1.65f, 6.95f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.2f, -0.9f)
                arcToRelative(2.14f, 2.14f, 0f, false, true, 0.23f, -0.26f)
                curveToRelative(0.14f, -0.15f, 0.34f, -0.33f, 0.6f, -0.52f)
                arcToRelative(3.86f, 3.86f, 0f, false, true, 2.27f, -0.77f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                arcToRelative(2.9f, 2.9f, 0f, false, true, -1.03f, 2.28f)
                curveToRelative(-0.47f, 0.4f, -1.06f, 0.73f, -1.57f, 1f)
                lineToRelative(-0.29f, 0.16f)
                curveToRelative(-0.62f, 0.34f, -1.13f, 0.66f, -1.5f, 1.11f)
                curveToRelative(-0.24f, 0.3f, -0.45f, 0.68f, -0.54f, 1.2f)
                horizontalLineToRelative(4.18f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                curveToRelative(0f, -1.25f, 0.36f, -2.18f, 0.95f, -2.9f)
                arcToRelative(6.4f, 6.4f, 0f, false, true, 1.94f, -1.48f)
                lineToRelative(0.34f, -0.18f)
                curveToRelative(0.52f, -0.28f, 0.92f, -0.5f, 1.24f, -0.78f)
                curveToRelative(0.34f, -0.3f, 0.53f, -0.63f, 0.53f, -1.16f)
                curveTo(14f, 8.78f, 13.22f, 8f, 12.25f, 8f)
                curveToRelative(-0.57f, 0f, -1.05f, 0.23f, -1.4f, 0.48f)
                arcToRelative(2.96f, 2.96f, 0f, false, false, -0.5f, 0.47f)
                close()
            }
        }.build()
        return _NumberCircle224!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle224: ImageVector? = null
