package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SparkleCircle16: ImageVector
    get() {
        if (_SparkleCircle16 != null) {
            return _SparkleCircle16!!
        }
        _SparkleCircle16 = ImageVector.Builder(
            name = "SparkleCircle16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, true, true, 0f, 14f)
                arcTo(7f, 7f, 0f, false, true, 8f, 1f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, 12f)
                arcTo(6f, 6f, 0f, false, false, 8f, 2f)
                close()
                moveToRelative(1.46f, 6.4f)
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
                moveTo(5.74f, 4.29f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 1.52f, 0f)
                lineToRelative(0.23f, 0.66f)
                curveToRelative(0.1f, 0.26f, 0.3f, 0.47f, 0.56f, 0.56f)
                lineToRelative(0.67f, 0.23f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 0f, 1.52f)
                lineToRelative(-0.67f, 0.23f)
                curveToRelative(-0.26f, 0.1f, -0.47f, 0.3f, -0.56f, 0.56f)
                lineToRelative(-0.23f, 0.67f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, -1.52f, 0f)
                lineToRelative(-0.23f, -0.67f)
                arcToRelative(0.92f, 0.92f, 0f, false, false, -0.56f, -0.56f)
                lineToRelative(-0.66f, -0.23f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 0f, -1.52f)
                lineToRelative(0.66f, -0.23f)
                curveToRelative(0.26f, -0.1f, 0.47f, -0.3f, 0.56f, -0.56f)
                lineToRelative(0.23f, -0.66f)
                close()
            }
        }.build()
        return _SparkleCircle16!!
    }

@Suppress("ObjectPropertyName")
private var _SparkleCircle16: ImageVector? = null
