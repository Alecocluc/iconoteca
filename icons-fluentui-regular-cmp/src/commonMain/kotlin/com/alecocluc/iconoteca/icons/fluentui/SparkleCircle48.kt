package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SparkleCircle48: ImageVector
    get() {
        if (_SparkleCircle48 != null) {
            return _SparkleCircle48!!
        }
        _SparkleCircle48 = ImageVector.Builder(
            name = "SparkleCircle48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.12f, 12.33f)
                arcToRelative(2f, 2f, 0f, false, true, 3.77f, 0f)
                lineToRelative(0.91f, 2.6f)
                curveToRelative(0.22f, 0.59f, 0.69f, 1.06f, 1.28f, 1.27f)
                lineToRelative(2.59f, 0.92f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 3.77f)
                lineToRelative(-2.59f, 0.91f)
                arcToRelative(2.1f, 2.1f, 0f, false, false, -1.28f, 1.28f)
                lineToRelative(-0.91f, 2.59f)
                arcToRelative(2f, 2f, 0f, false, true, -3.77f, 0f)
                lineToRelative(-0.92f, -2.59f)
                arcToRelative(2.1f, 2.1f, 0f, false, false, -1.28f, -1.28f)
                lineToRelative(-2.59f, -0.91f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -3.77f)
                lineToRelative(2.6f, -0.92f)
                arcToRelative(2.1f, 2.1f, 0f, false, false, 1.27f, -1.28f)
                lineToRelative(0.92f, -2.59f)
                close()
                moveTo(31.42f, 25f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.83f, 0f)
                lineToRelative(-0.69f, 1.94f)
                curveToRelative(-0.16f, 0.45f, -0.51f, 0.8f, -0.96f, 0.96f)
                lineToRelative(-1.94f, 0.69f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.82f)
                lineToRelative(1.94f, 0.69f)
                curveToRelative(0.45f, 0.16f, 0.8f, 0.51f, 0.96f, 0.96f)
                lineTo(28.6f, 35f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.82f, 0f)
                lineToRelative(0.7f, -1.94f)
                curveToRelative(0.15f, -0.45f, 0.5f, -0.8f, 0.95f, -0.96f)
                lineToRelative(1.94f, -0.69f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.82f)
                lineToRelative(-1.94f, -0.7f)
                curveToRelative(-0.45f, -0.15f, -0.8f, -0.5f, -0.96f, -0.95f)
                lineTo(31.41f, 25f)
                close()
                moveTo(4f, 24f)
                arcToRelative(20f, 20f, 0f, true, true, 40f, 0f)
                arcToRelative(20f, 20f, 0f, false, true, -40f, 0f)
                close()
                moveTo(24f, 6.5f)
                arcToRelative(17.5f, 17.5f, 0f, true, false, 0f, 35f)
                arcToRelative(17.5f, 17.5f, 0f, false, false, 0f, -35f)
                close()
            }
        }.build()
        return _SparkleCircle48!!
    }

@Suppress("ObjectPropertyName")
private var _SparkleCircle48: ImageVector? = null
