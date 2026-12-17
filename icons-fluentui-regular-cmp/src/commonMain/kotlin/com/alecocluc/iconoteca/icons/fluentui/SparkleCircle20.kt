package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SparkleCircle20: ImageVector
    get() {
        if (_SparkleCircle20 != null) {
            return _SparkleCircle20!!
        }
        _SparkleCircle20 = ImageVector.Builder(
            name = "SparkleCircle20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 3f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, 14f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, -14f)
                close()
                moveToRelative(-8f, 7f)
                arcToRelative(8f, 8f, 0f, true, true, 16f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(5.17f, -4.42f)
                arcToRelative(0.87f, 0.87f, 0f, false, true, 1.65f, 0f)
                lineToRelative(0.26f, 0.73f)
                curveToRelative(0.1f, 0.28f, 0.33f, 0.5f, 0.61f, 0.6f)
                lineToRelative(0.73f, 0.26f)
                arcToRelative(0.87f, 0.87f, 0f, false, true, 0f, 1.65f)
                lineToRelative(-0.73f, 0.26f)
                arcToRelative(1f, 1f, 0f, false, false, -0.6f, 0.61f)
                lineToRelative(-0.27f, 0.73f)
                arcToRelative(0.87f, 0.87f, 0f, false, true, -1.65f, 0f)
                lineToRelative(-0.25f, -0.73f)
                arcToRelative(1f, 1f, 0f, false, false, -0.61f, -0.6f)
                lineToRelative(-0.73f, -0.27f)
                arcToRelative(0.88f, 0.88f, 0f, false, true, 0f, -1.65f)
                lineToRelative(0.73f, -0.25f)
                arcToRelative(1f, 1f, 0f, false, false, 0.6f, -0.61f)
                lineToRelative(0.26f, -0.73f)
                close()
                moveToRelative(5.5f, 4.42f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, -1.34f, 0f)
                lineToRelative(-0.18f, 0.6f)
                arcToRelative(0.83f, 0.83f, 0f, false, true, -0.56f, 0.55f)
                lineToRelative(-0.59f, 0.18f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, 0f, 1.34f)
                lineToRelative(0.6f, 0.18f)
                curveToRelative(0.26f, 0.08f, 0.47f, 0.29f, 0.55f, 0.56f)
                lineToRelative(0.18f, 0.6f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, 1.34f, 0f)
                lineToRelative(0.18f, -0.6f)
                arcToRelative(0.83f, 0.83f, 0f, false, true, 0.56f, -0.56f)
                lineToRelative(0.6f, -0.18f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, 0f, -1.34f)
                lineToRelative(-0.6f, -0.18f)
                arcToRelative(0.83f, 0.83f, 0f, false, true, -0.56f, -0.56f)
                lineToRelative(-0.18f, -0.59f)
                close()
            }
        }.build()
        return _SparkleCircle20!!
    }

@Suppress("ObjectPropertyName")
private var _SparkleCircle20: ImageVector? = null
