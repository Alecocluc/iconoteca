package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SparkleCircleOff28: ImageVector
    get() {
        if (_SparkleCircleOff28 != null) {
            return _SparkleCircleOff28!!
        }
        _SparkleCircleOff28 = ImageVector.Builder(
            name = "SparkleCircleOff28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24.72f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineTo(23f, 6.06f)
                arcTo(12f, 12f, 0f, false, true, 6.07f, 23f)
                lineToRelative(-2.79f, 2.79f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(22.5f, -22.5f)
                close()
                moveToRelative(-6.4f, 12.36f)
                arcToRelative(0.87f, 0.87f, 0f, false, false, -1.64f, 0f)
                lineToRelative(-0.4f, 1.13f)
                curveToRelative(-0.1f, 0.27f, -0.3f, 0.47f, -0.56f, 0.56f)
                lineToRelative(-1.14f, 0.4f)
                arcToRelative(0.88f, 0.88f, 0f, false, false, 0f, 1.66f)
                lineToRelative(1.14f, 0.4f)
                curveToRelative(0.26f, 0.09f, 0.46f, 0.3f, 0.56f, 0.56f)
                lineToRelative(0.4f, 1.13f)
                arcToRelative(0.87f, 0.87f, 0f, false, false, 1.65f, 0f)
                lineToRelative(0.4f, -1.14f)
                curveToRelative(0.09f, -0.26f, 0.3f, -0.46f, 0.56f, -0.56f)
                lineToRelative(1.13f, -0.4f)
                arcToRelative(0.87f, 0.87f, 0f, false, false, 0f, -1.65f)
                lineToRelative(-1.13f, -0.4f)
                arcToRelative(0.92f, 0.92f, 0f, false, true, -0.56f, -0.56f)
                lineToRelative(-0.4f, -1.13f)
                close()
                moveTo(14f, 2f)
                curveToRelative(2.5f, 0f, 4.82f, 0.77f, 6.74f, 2.07f)
                lineToRelative(-6.13f, 6.14f)
                lineToRelative(-0.81f, -0.29f)
                curveToRelative(-0.34f, -0.11f, -0.6f, -0.38f, -0.72f, -0.71f)
                lineToRelative(-0.52f, -1.46f)
                curveToRelative(-0.35f, -1f, -1.77f, -1f, -2.12f, 0f)
                lineTo(9.93f, 9.2f)
                curveToRelative(-0.12f, 0.34f, -0.39f, 0.6f, -0.72f, 0.72f)
                lineToRelative(-1.46f, 0.52f)
                curveToRelative(-1f, 0.35f, -1f, 1.77f, 0f, 2.12f)
                lineToRelative(1.46f, 0.52f)
                curveToRelative(0.33f, 0.11f, 0.6f, 0.38f, 0.72f, 0.71f)
                lineToRelative(0.28f, 0.81f)
                lineToRelative(-6.14f, 6.14f)
                arcTo(12f, 12f, 0f, false, true, 14f, 2f)
                close()
            }
        }.build()
        return _SparkleCircleOff28!!
    }

@Suppress("ObjectPropertyName")
private var _SparkleCircleOff28: ImageVector? = null
