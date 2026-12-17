package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SparkleCircle32: ImageVector
    get() {
        if (_SparkleCircle32 != null) {
            return _SparkleCircle32!!
        }
        _SparkleCircle32 = ImageVector.Builder(
            name = "SparkleCircle32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.2f, 8.92f)
                arcToRelative(1.37f, 1.37f, 0f, false, true, 2.6f, 0f)
                lineToRelative(0.63f, 1.78f)
                curveToRelative(0.14f, 0.4f, 0.47f, 0.73f, 0.88f, 0.87f)
                lineToRelative(1.77f, 0.63f)
                arcToRelative(1.37f, 1.37f, 0f, false, true, 0f, 2.6f)
                lineToRelative(-1.77f, 0.63f)
                curveToRelative(-0.41f, 0.14f, -0.74f, 0.46f, -0.88f, 0.87f)
                lineToRelative(-0.63f, 1.78f)
                arcToRelative(1.37f, 1.37f, 0f, false, true, -2.6f, 0f)
                lineToRelative(-0.62f, -1.77f)
                arcToRelative(1.44f, 1.44f, 0f, false, false, -0.88f, -0.88f)
                lineToRelative(-1.78f, -0.63f)
                arcToRelative(1.37f, 1.37f, 0f, false, true, 0f, -2.6f)
                lineToRelative(1.78f, -0.63f)
                curveToRelative(0.4f, -0.14f, 0.73f, -0.46f, 0.88f, -0.88f)
                lineToRelative(0.62f, -1.77f)
                close()
                moveToRelative(9.13f, 8.66f)
                arcToRelative(0.87f, 0.87f, 0f, false, false, -1.65f, 0f)
                lineToRelative(-0.4f, 1.13f)
                curveToRelative(-0.1f, 0.27f, -0.3f, 0.47f, -0.56f, 0.56f)
                lineToRelative(-1.14f, 0.4f)
                arcToRelative(0.87f, 0.87f, 0f, false, false, 0f, 1.65f)
                lineToRelative(1.14f, 0.4f)
                curveToRelative(0.26f, 0.1f, 0.46f, 0.3f, 0.56f, 0.57f)
                lineToRelative(0.4f, 1.13f)
                arcToRelative(0.87f, 0.87f, 0f, false, false, 1.64f, 0f)
                lineToRelative(0.4f, -1.14f)
                curveToRelative(0.1f, -0.26f, 0.3f, -0.46f, 0.57f, -0.55f)
                lineToRelative(1.13f, -0.4f)
                arcToRelative(0.87f, 0.87f, 0f, false, false, 0f, -1.65f)
                lineToRelative(-1.13f, -0.4f)
                arcToRelative(0.92f, 0.92f, 0f, false, true, -0.56f, -0.56f)
                lineToRelative(-0.4f, -1.14f)
                close()
                moveTo(2f, 16f)
                arcToRelative(14f, 14f, 0f, true, true, 28f, 0f)
                arcToRelative(14f, 14f, 0f, false, true, -28f, 0f)
                close()
                moveTo(16f, 4f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
            }
        }.build()
        return _SparkleCircle32!!
    }

@Suppress("ObjectPropertyName")
private var _SparkleCircle32: ImageVector? = null
