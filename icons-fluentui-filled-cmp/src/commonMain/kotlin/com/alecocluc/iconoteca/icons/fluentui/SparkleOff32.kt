package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SparkleOff32: ImageVector
    get() {
        if (_SparkleOff32 != null) {
            return _SparkleOff32!!
        }
        _SparkleOff32 = ImageVector.Builder(
            name = "SparkleOff32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(28.3f, 2.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 1.4f)
                lineToRelative(-26f, 26f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.4f)
                lineToRelative(26f, -26f)
                close()
                moveToRelative(-4.57f, 14.72f)
                arcToRelative(1.73f, 1.73f, 0f, false, true, 1.38f, 1.15f)
                lineToRelative(0.54f, 1.67f)
                arcToRelative(2.33f, 2.33f, 0f, false, false, 1.48f, 1.47f)
                lineToRelative(1.65f, 0.54f)
                arcToRelative(1.73f, 1.73f, 0f, false, true, 0.05f, 3.3f)
                lineToRelative(-1.67f, 0.54f)
                arcToRelative(2.27f, 2.27f, 0f, false, false, -1.47f, 1.47f)
                lineToRelative(-0.54f, 1.65f)
                arcTo(1.76f, 1.76f, 0f, false, true, 23.5f, 30f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -1.64f, -1.16f)
                lineToRelative(-0.54f, -1.68f)
                arcToRelative(2.29f, 2.29f, 0f, false, false, -1.48f, -1.48f)
                lineToRelative(-1.65f, -0.53f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -0.7f, -2.86f)
                curveToRelative(0.19f, -0.2f, 0.42f, -0.35f, 0.67f, -0.43f)
                lineToRelative(1.68f, -0.55f)
                arcToRelative(2.33f, 2.33f, 0f, false, false, 1.44f, -1.47f)
                lineToRelative(0.54f, -1.65f)
                arcToRelative(1.74f, 1.74f, 0f, false, true, 1.9f, -1.17f)
                close()
                moveTo(11.95f, 3f)
                arcToRelative(2.06f, 2.06f, 0f, false, true, 1.96f, 1.37f)
                lineToRelative(0.8f, 2.44f)
                arcToRelative(3.83f, 3.83f, 0f, false, false, 2.42f, 2.43f)
                lineToRelative(1.58f, 0.51f)
                lineToRelative(-8.96f, 8.96f)
                lineToRelative(-0.5f, -1.53f)
                arcToRelative(3.81f, 3.81f, 0f, false, false, -2.44f, -2.44f)
                lineToRelative(-2.4f, -0.78f)
                arcToRelative(2.08f, 2.08f, 0f, false, true, -0.03f, -3.93f)
                lineToRelative(2.44f, -0.79f)
                arcToRelative(3.85f, 3.85f, 0f, false, false, 2.36f, -2.38f)
                lineToRelative(0.8f, -2.45f)
                arcTo(2.07f, 2.07f, 0f, false, true, 11.95f, 3f)
                close()
            }
        }.build()
        return _SparkleOff32!!
    }

@Suppress("ObjectPropertyName")
private var _SparkleOff32: ImageVector? = null
