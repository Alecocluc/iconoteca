package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle020: ImageVector
    get() {
        if (_NumberCircle020 != null) {
            return _NumberCircle020!!
        }
        _NumberCircle020 = ImageVector.Builder(
            name = "NumberCircle020",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 10f)
                arcToRelative(7f, 7f, 0f, true, true, -14f, 0f)
                arcToRelative(7f, 7f, 0f, false, true, 14f, 0f)
                close()
                moveToRelative(-7f, 8f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, -16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveToRelative(-2f, -8f)
                curveToRelative(0f, -1.07f, 0.15f, -1.97f, 0.49f, -2.6f)
                curveToRelative(0.16f, -0.3f, 0.36f, -0.51f, 0.6f, -0.66f)
                curveToRelative(0.23f, -0.15f, 0.52f, -0.24f, 0.91f, -0.24f)
                reflectiveCurveToRelative(0.68f, 0.1f, 0.92f, 0.24f)
                curveToRelative(0.23f, 0.15f, 0.43f, 0.37f, 0.6f, 0.67f)
                curveToRelative(0.33f, 0.62f, 0.48f, 1.52f, 0.48f, 2.59f)
                curveToRelative(0f, 1.07f, -0.15f, 1.97f, -0.49f, 2.6f)
                curveToRelative(-0.16f, 0.3f, -0.36f, 0.51f, -0.6f, 0.66f)
                curveToRelative(-0.23f, 0.15f, -0.52f, 0.24f, -0.91f, 0.24f)
                reflectiveCurveToRelative(-0.68f, -0.1f, -0.92f, -0.24f)
                arcToRelative(1.74f, 1.74f, 0f, false, true, -0.6f, -0.67f)
                arcTo(5.65f, 5.65f, 0f, false, true, 8f, 10f)
                close()
                moveToRelative(2f, -4.5f)
                curveToRelative(-0.55f, 0f, -1.04f, 0.13f, -1.45f, 0.4f)
                curveToRelative(-0.4f, 0.25f, -0.72f, 0.61f, -0.94f, 1.03f)
                arcTo(6.6f, 6.6f, 0f, false, false, 7f, 10f)
                curveToRelative(0f, 1.14f, 0.16f, 2.23f, 0.6f, 3.07f)
                curveToRelative(0.23f, 0.42f, 0.54f, 0.78f, 0.95f, 1.04f)
                curveToRelative(0.41f, 0.26f, 0.9f, 0.39f, 1.45f, 0.39f)
                curveToRelative(0.55f, 0f, 1.04f, -0.13f, 1.45f, -0.4f)
                curveToRelative(0.4f, -0.25f, 0.72f, -0.61f, 0.94f, -1.03f)
                curveToRelative(0.45f, -0.84f, 0.61f, -1.93f, 0.61f, -3.07f)
                arcToRelative(6.6f, 6.6f, 0f, false, false, -0.6f, -3.07f)
                arcToRelative(2.74f, 2.74f, 0f, false, false, -0.95f, -1.04f)
                curveToRelative(-0.41f, -0.26f, -0.9f, -0.39f, -1.45f, -0.39f)
                close()
            }
        }.build()
        return _NumberCircle020!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle020: ImageVector? = null
