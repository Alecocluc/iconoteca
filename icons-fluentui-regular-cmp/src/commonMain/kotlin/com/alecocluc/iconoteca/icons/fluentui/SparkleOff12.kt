package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SparkleOff12: ImageVector
    get() {
        if (_SparkleOff12 != null) {
            return _SparkleOff12!!
        }
        _SparkleOff12 = ImageVector.Builder(
            name = "SparkleOff12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.9f, 6.33f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, 1.2f, 0f)
                lineToRelative(0.05f, 0.1f)
                lineToRelative(0.25f, 0.62f)
                curveToRelative(0.1f, 0.25f, 0.3f, 0.45f, 0.55f, 0.55f)
                lineToRelative(0.62f, 0.25f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, 0f, 1.3f)
                lineToRelative(-0.62f, 0.25f)
                arcToRelative(1f, 1f, 0f, false, false, -0.55f, 0.55f)
                lineToRelative(-0.25f, 0.62f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, -1.3f, 0f)
                lineToRelative(-0.25f, -0.62f)
                arcToRelative(1f, 1f, 0f, false, false, -0.55f, -0.55f)
                lineToRelative(-0.62f, -0.25f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, 0f, -1.3f)
                lineToRelative(0.62f, -0.25f)
                arcToRelative(1f, 1f, 0f, false, false, 0.55f, -0.55f)
                lineToRelative(0.25f, -0.62f)
                lineToRelative(0.05f, -0.1f)
                close()
                moveToRelative(2.25f, -5.18f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineToRelative(-9f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(9f, -9f)
                close()
                moveTo(8.5f, 7.48f)
                arcTo(2f, 2f, 0f, false, true, 7.48f, 8.5f)
                arcTo(2f, 2f, 0f, false, true, 8.5f, 9.52f)
                arcTo(2f, 2f, 0f, false, true, 9.52f, 8.5f)
                arcTo(2f, 2f, 0f, false, true, 8.5f, 7.48f)
                close()
                moveToRelative(-4.68f, -6.1f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 1.42f, 0.12f)
                lineToRelative(0.5f, 1.21f)
                curveToRelative(0.1f, 0.25f, 0.3f, 0.45f, 0.55f, 0.55f)
                lineToRelative(0.23f, 0.1f)
                lineToRelative(-0.76f, 0.76f)
                arcToRelative(2f, 2f, 0f, false, true, -0.94f, -1.03f)
                lineToRelative(-0.32f, -0.76f)
                lineToRelative(-0.32f, 0.76f)
                arcTo(2f, 2f, 0f, false, true, 3.1f, 4.2f)
                lineToRelative(-0.76f, 0.3f)
                lineToRelative(0.76f, 0.33f)
                arcToRelative(2f, 2f, 0f, false, true, 1.03f, 0.94f)
                lineToRelative(-0.76f, 0.76f)
                lineToRelative(-0.1f, -0.23f)
                arcToRelative(1f, 1f, 0f, false, false, -0.55f, -0.55f)
                lineToRelative(-1.21f, -0.5f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 0f, -1.48f)
                lineToRelative(1.21f, -0.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0.55f, -0.55f)
                lineToRelative(0.5f, -1.21f)
                lineToRelative(0.06f, -0.12f)
                close()
            }
        }.build()
        return _SparkleOff12!!
    }

@Suppress("ObjectPropertyName")
private var _SparkleOff12: ImageVector? = null
