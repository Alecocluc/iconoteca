package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SparkleOff16: ImageVector
    get() {
        if (_SparkleOff16 != null) {
            return _SparkleOff16!!
        }
        _SparkleOff16 = ImageVector.Builder(
            name = "SparkleOff16",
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
                lineToRelative(-13f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(13f, -13f)
                close()
                moveTo(11.1f, 8f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 0.64f, 0.53f)
                lineToRelative(0.25f, 0.78f)
                arcToRelative(1.08f, 1.08f, 0f, false, false, 0.68f, 0.68f)
                lineToRelative(0.77f, 0.24f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 0.02f, 1.52f)
                lineToRelative(-0.77f, 0.26f)
                arcToRelative(1.05f, 1.05f, 0f, false, false, -0.68f, 0.68f)
                lineToRelative(-0.25f, 0.76f)
                arcTo(0.81f, 0.81f, 0f, false, true, 11f, 14f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, -0.76f, -0.54f)
                lineTo(10f, 12.7f)
                arcToRelative(1.06f, 1.06f, 0f, false, false, -0.68f, -0.68f)
                lineToRelative(-0.76f, -0.25f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, -0.02f, -1.52f)
                lineToRelative(0.78f, -0.25f)
                arcToRelative(1.08f, 1.08f, 0f, false, false, 0.66f, -0.68f)
                lineToRelative(0.25f, -0.77f)
                arcTo(0.8f, 0.8f, 0f, false, true, 11.1f, 8f)
                close()
                moveToRelative(-0.17f, 1.62f)
                arcToRelative(2.11f, 2.11f, 0f, false, true, -1.3f, 1.31f)
                lineToRelative(-0.19f, 0.07f)
                lineToRelative(0.18f, 0.06f)
                arcToRelative(2.08f, 2.08f, 0f, false, true, 1.32f, 1.32f)
                lineToRelative(0.06f, 0.18f)
                lineToRelative(0.06f, -0.18f)
                arcToRelative(2.08f, 2.08f, 0f, false, true, 1.31f, -1.32f)
                lineToRelative(0.19f, -0.06f)
                lineToRelative(-0.2f, -0.06f)
                arcToRelative(2.08f, 2.08f, 0f, false, true, -1.32f, -1.32f)
                lineToRelative(-0.06f, -0.18f)
                lineToRelative(-0.05f, 0.18f)
                close()
                moveTo(5.98f, 2f)
                arcToRelative(0.92f, 0.92f, 0f, false, true, 0.87f, 0.61f)
                lineTo(7.2f, 3.7f)
                arcToRelative(1.7f, 1.7f, 0f, false, false, 1.08f, 1.08f)
                lineToRelative(0.62f, 0.2f)
                lineToRelative(-0.79f, 0.78f)
                lineToRelative(-0.14f, -0.04f)
                arcToRelative(2.7f, 2.7f, 0f, false, true, -1.72f, -1.71f)
                lineToRelative(-0.28f, -0.87f)
                lineToRelative(-0.26f, 0.86f)
                arcTo(2.78f, 2.78f, 0f, false, true, 4f, 5.72f)
                lineTo(3.16f, 6f)
                lineToRelative(0.86f, 0.26f)
                arcTo(2.74f, 2.74f, 0f, false, true, 5.73f, 8f)
                lineToRelative(0.04f, 0.12f)
                lineToRelative(-0.8f, 0.8f)
                lineToRelative(-0.2f, -0.6f)
                arcTo(1.7f, 1.7f, 0f, false, false, 3.7f, 7.2f)
                lineToRelative(-1.07f, -0.34f)
                arcToRelative(0.92f, 0.92f, 0f, false, true, -0.01f, -1.74f)
                lineToRelative(1.08f, -0.35f)
                arcToRelative(1.71f, 1.71f, 0f, false, false, 1.05f, -1.06f)
                lineToRelative(0.35f, -1.1f)
                arcTo(0.92f, 0.92f, 0f, false, true, 5.98f, 2f)
                close()
            }
        }.build()
        return _SparkleOff16!!
    }

@Suppress("ObjectPropertyName")
private var _SparkleOff16: ImageVector? = null
