package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SparkleCircleOff16: ImageVector
    get() {
        if (_SparkleCircleOff16 != null) {
            return _SparkleCircleOff16!!
        }
        _SparkleCircleOff16 = ImageVector.Builder(
            name = "SparkleCircleOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineTo(13.3f, 3.42f)
                arcToRelative(7f, 7f, 0f, false, true, -9.87f, 9.87f)
                lineToRelative(-1.57f, 1.56f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineToRelative(13f, -13f)
                close()
                moveTo(4.13f, 12.58f)
                arcToRelative(6f, 6f, 0f, false, false, 8.45f, -8.45f)
                lineToRelative(-8.45f, 8.45f)
                close()
                moveTo(9.46f, 8.4f)
                arcToRelative(0.56f, 0.56f, 0f, false, true, 1.08f, 0f)
                lineToRelative(0.14f, 0.47f)
                curveToRelative(0.06f, 0.22f, 0.23f, 0.39f, 0.45f, 0.45f)
                lineToRelative(0.47f, 0.14f)
                curveToRelative(0.53f, 0.16f, 0.53f, 0.92f, 0f, 1.08f)
                lineToRelative(-0.47f, 0.14f)
                arcToRelative(0.67f, 0.67f, 0f, false, false, -0.45f, 0.45f)
                lineToRelative(-0.14f, 0.47f)
                arcToRelative(0.56f, 0.56f, 0f, false, true, -1.08f, 0f)
                lineToRelative(-0.14f, -0.47f)
                arcToRelative(0.67f, 0.67f, 0f, false, false, -0.45f, -0.45f)
                lineToRelative(-0.47f, -0.14f)
                arcToRelative(0.56f, 0.56f, 0f, false, true, 0f, -1.08f)
                lineToRelative(0.47f, -0.14f)
                arcToRelative(0.67f, 0.67f, 0f, false, false, 0.45f, -0.45f)
                lineToRelative(0.14f, -0.47f)
                close()
                moveTo(8f, 1f)
                curveToRelative(1.39f, 0f, 2.68f, 0.4f, 3.77f, 1.1f)
                lineToRelative(-0.72f, 0.73f)
                arcToRelative(6f, 6f, 0f, false, false, -8.22f, 8.22f)
                lineToRelative(-0.73f, 0.72f)
                arcTo(7f, 7f, 0f, false, true, 8f, 1f)
                close()
                moveTo(5.74f, 4.29f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 1.52f, 0f)
                lineToRelative(0.23f, 0.66f)
                curveToRelative(0.1f, 0.26f, 0.3f, 0.47f, 0.56f, 0.56f)
                lineToRelative(0.24f, 0.08f)
                lineToRelative(-2.7f, 2.7f)
                lineToRelative(-0.08f, -0.24f)
                arcToRelative(0.92f, 0.92f, 0f, false, false, -0.56f, -0.56f)
                lineToRelative(-0.66f, -0.23f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 0f, -1.52f)
                lineToRelative(0.66f, -0.23f)
                curveToRelative(0.26f, -0.1f, 0.47f, -0.3f, 0.56f, -0.56f)
                lineToRelative(0.23f, -0.66f)
                close()
            }
        }.build()
        return _SparkleCircleOff16!!
    }

@Suppress("ObjectPropertyName")
private var _SparkleCircleOff16: ImageVector? = null
