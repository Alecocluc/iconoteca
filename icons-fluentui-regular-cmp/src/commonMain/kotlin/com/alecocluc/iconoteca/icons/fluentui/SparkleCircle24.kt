package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SparkleCircle24: ImageVector
    get() {
        if (_SparkleCircle24 != null) {
            return _SparkleCircle24!!
        }
        _SparkleCircle24 = ImageVector.Builder(
            name = "SparkleCircle24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 3.5f)
                arcToRelative(8.5f, 8.5f, 0f, true, false, 0f, 17f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 0f, -17f)
                close()
                moveTo(2f, 12f)
                arcToRelative(10f, 10f, 0f, true, true, 20f, 0f)
                arcToRelative(10f, 10f, 0f, false, true, -20f, 0f)
                close()
                moveToRelative(6.56f, -5.83f)
                arcToRelative(1f, 1f, 0f, false, true, 1.88f, 0f)
                lineToRelative(0.46f, 1.3f)
                curveToRelative(0.1f, 0.29f, 0.34f, 0.52f, 0.64f, 0.63f)
                lineToRelative(1.3f, 0.46f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.88f)
                lineToRelative(-1.3f, 0.46f)
                curveToRelative(-0.3f, 0.1f, -0.53f, 0.34f, -0.64f, 0.64f)
                lineToRelative(-0.46f, 1.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.88f, 0f)
                lineToRelative(-0.46f, -1.3f)
                curveToRelative(-0.1f, -0.3f, -0.34f, -0.53f, -0.64f, -0.64f)
                lineToRelative(-1.3f, -0.46f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.88f)
                lineToRelative(1.3f, -0.46f)
                curveToRelative(0.3f, -0.1f, 0.54f, -0.34f, 0.64f, -0.64f)
                lineToRelative(0.46f, -1.3f)
                close()
                moveToRelative(7.39f, 6.54f)
                arcToRelative(0.99f, 0.99f, 0f, false, false, -1.9f, 0f)
                lineToRelative(-0.18f, 0.6f)
                arcToRelative(0.85f, 0.85f, 0f, false, true, -0.57f, 0.56f)
                lineToRelative(-0.6f, 0.18f)
                arcToRelative(0.99f, 0.99f, 0f, false, false, 0f, 1.9f)
                lineToRelative(0.6f, 0.18f)
                curveToRelative(0.28f, 0.08f, 0.49f, 0.3f, 0.57f, 0.57f)
                lineToRelative(0.18f, 0.6f)
                arcToRelative(0.99f, 0.99f, 0f, false, false, 1.9f, 0f)
                lineToRelative(0.18f, -0.6f)
                curveToRelative(0.08f, -0.27f, 0.3f, -0.49f, 0.57f, -0.57f)
                lineToRelative(0.6f, -0.18f)
                arcToRelative(0.99f, 0.99f, 0f, false, false, 0f, -1.9f)
                lineToRelative(-0.6f, -0.18f)
                arcToRelative(0.85f, 0.85f, 0f, false, true, -0.57f, -0.57f)
                lineToRelative(-0.18f, -0.6f)
                close()
            }
        }.build()
        return _SparkleCircle24!!
    }

@Suppress("ObjectPropertyName")
private var _SparkleCircle24: ImageVector? = null
