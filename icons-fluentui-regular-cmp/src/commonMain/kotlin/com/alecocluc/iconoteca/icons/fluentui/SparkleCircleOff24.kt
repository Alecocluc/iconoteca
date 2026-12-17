package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SparkleCircleOff24: ImageVector
    get() {
        if (_SparkleCircleOff24 != null) {
            return _SparkleCircleOff24!!
        }
        _SparkleCircleOff24 = ImageVector.Builder(
            name = "SparkleCircleOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.72f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-2.2f, 2.2f)
                arcToRelative(10f, 10f, 0f, false, true, -14.1f, 14.1f)
                lineToRelative(-2.2f, 2.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(18.5f, -18.5f)
                close()
                moveTo(6.54f, 18.52f)
                arcTo(8.5f, 8.5f, 0f, false, false, 18.51f, 6.55f)
                lineTo(6.55f, 18.51f)
                close()
                moveToRelative(7.51f, -5.81f)
                curveToRelative(0.28f, -0.95f, 1.62f, -0.94f, 1.9f, 0f)
                lineToRelative(0.18f, 0.6f)
                curveToRelative(0.08f, 0.27f, 0.3f, 0.48f, 0.57f, 0.56f)
                lineToRelative(0.6f, 0.18f)
                arcToRelative(0.99f, 0.99f, 0f, false, true, 0f, 1.9f)
                lineToRelative(-0.6f, 0.18f)
                arcToRelative(0.85f, 0.85f, 0f, false, false, -0.57f, 0.57f)
                lineToRelative(-0.18f, 0.6f)
                curveToRelative(-0.28f, 0.94f, -1.62f, 0.94f, -1.9f, 0f)
                lineToRelative(-0.18f, -0.6f)
                arcToRelative(0.85f, 0.85f, 0f, false, false, -0.57f, -0.57f)
                lineToRelative(-0.6f, -0.18f)
                arcToRelative(0.99f, 0.99f, 0f, false, true, 0f, -1.9f)
                lineToRelative(0.6f, -0.18f)
                curveToRelative(0.28f, -0.08f, 0.49f, -0.3f, 0.57f, -0.57f)
                lineToRelative(0.18f, -0.6f)
                close()
                moveTo(12f, 2f)
                curveToRelative(1.95f, 0f, 3.76f, 0.56f, 5.3f, 1.52f)
                lineToRelative(-1.1f, 1.1f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, -11.6f, 11.6f)
                lineToRelative(-1.08f, 1.08f)
                arcTo(10f, 10f, 0f, false, true, 12f, 2f)
                close()
                moveTo(8.56f, 6.17f)
                arcToRelative(1f, 1f, 0f, false, true, 1.88f, 0f)
                lineToRelative(0.46f, 1.3f)
                curveToRelative(0.1f, 0.29f, 0.34f, 0.52f, 0.64f, 0.63f)
                lineToRelative(0.87f, 0.3f)
                lineToRelative(-4f, 4.01f)
                lineToRelative(-0.3f, -0.87f)
                curveToRelative(-0.12f, -0.3f, -0.35f, -0.53f, -0.65f, -0.64f)
                lineToRelative(-1.3f, -0.46f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.88f)
                lineToRelative(1.3f, -0.46f)
                curveToRelative(0.3f, -0.1f, 0.53f, -0.34f, 0.64f, -0.64f)
                lineToRelative(0.46f, -1.3f)
                close()
            }
        }.build()
        return _SparkleCircleOff24!!
    }

@Suppress("ObjectPropertyName")
private var _SparkleCircleOff24: ImageVector? = null
