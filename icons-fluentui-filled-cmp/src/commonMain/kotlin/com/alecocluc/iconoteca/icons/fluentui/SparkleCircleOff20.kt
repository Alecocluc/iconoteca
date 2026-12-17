package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SparkleCircleOff20: ImageVector
    get() {
        if (_SparkleCircleOff20 != null) {
            return _SparkleCircleOff20!!
        }
        _SparkleCircleOff20 = ImageVector.Builder(
            name = "SparkleCircleOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.15f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineTo(16f, 4.71f)
                arcTo(8f, 8f, 0f, false, true, 4.7f, 16f)
                lineToRelative(-1.86f, 1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(15f, -15f)
                close()
                moveTo(12.67f, 10f)
                curveToRelative(-0.2f, -0.67f, -1.14f, -0.67f, -1.34f, 0f)
                lineToRelative(-0.18f, 0.6f)
                arcToRelative(0.83f, 0.83f, 0f, false, true, -0.56f, 0.55f)
                lineToRelative(-0.59f, 0.18f)
                curveToRelative(-0.67f, 0.2f, -0.66f, 1.14f, 0f, 1.34f)
                lineToRelative(0.6f, 0.18f)
                curveToRelative(0.26f, 0.08f, 0.47f, 0.29f, 0.55f, 0.56f)
                lineToRelative(0.18f, 0.6f)
                curveToRelative(0.2f, 0.66f, 1.14f, 0.66f, 1.34f, 0f)
                lineToRelative(0.18f, -0.6f)
                curveToRelative(0.08f, -0.27f, 0.29f, -0.48f, 0.56f, -0.56f)
                lineToRelative(0.6f, -0.18f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, 0f, -1.34f)
                lineToRelative(-0.6f, -0.18f)
                arcToRelative(0.84f, 0.84f, 0f, false, true, -0.56f, -0.56f)
                lineToRelative(-0.18f, -0.59f)
                close()
                moveTo(10f, 2f)
                curveToRelative(1.67f, 0f, 3.21f, 0.51f, 4.5f, 1.38f)
                lineToRelative(-3.9f, 3.9f)
                arcToRelative(0.91f, 0.91f, 0f, false, false, -0.18f, -0.1f)
                lineToRelative(-0.73f, -0.26f)
                arcToRelative(1f, 1f, 0f, false, true, -0.6f, -0.61f)
                lineToRelative(-0.26f, -0.73f)
                arcToRelative(0.88f, 0.88f, 0f, false, false, -1.66f, 0f)
                lineToRelative(-0.25f, 0.73f)
                arcToRelative(1f, 1f, 0f, false, true, -0.61f, 0.6f)
                lineToRelative(-0.73f, 0.26f)
                arcToRelative(0.87f, 0.87f, 0f, false, false, 0f, 1.65f)
                lineToRelative(0.73f, 0.26f)
                curveToRelative(0.28f, 0.1f, 0.5f, 0.33f, 0.6f, 0.61f)
                lineToRelative(0.26f, 0.73f)
                lineToRelative(0.1f, 0.19f)
                lineToRelative(-3.89f, 3.89f)
                arcTo(8f, 8f, 0f, false, true, 10f, 2f)
                close()
            }
        }.build()
        return _SparkleCircleOff20!!
    }

@Suppress("ObjectPropertyName")
private var _SparkleCircleOff20: ImageVector? = null
