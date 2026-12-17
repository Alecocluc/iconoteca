package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.LineAxis: ImageVector
    get() {
        if (_LineAxis != null) {
            return _LineAxis!!
        }
        _LineAxis = ImageVector.Builder(
            name = "LineAxis",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.34f, 6.77f)
                arcToRelative(1f, 1f, 0f, false, false, -1.45f, 0.04f)
                lineToRelative(-3.33f, 3.74f)
                lineToRelative(-5.65f, -5.24f)
                curveToRelative(-0.79f, -0.73f, -2.01f, -0.71f, -2.77f, 0.05f)
                lineTo(2.7f, 10.81f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(0.09f, 0.09f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineToRelative(5.44f, -5.45f)
                lineToRelative(5.59f, 5.19f)
                lineTo(13.5f, 14f)
                lineToRelative(-2.58f, -2.58f)
                curveToRelative(-0.78f, -0.78f, -2.05f, -0.78f, -2.83f, 0f)
                lineTo(2.7f, 16.8f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(0.1f, 0.09f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineToRelative(5.3f, -5.3f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.81f, 0.81f, 2.14f, 0.77f, 2.91f, -0.09f)
                lineToRelative(1.78f, -2.01f)
                lineToRelative(3.19f, 2.96f)
                curveToRelative(0.39f, 0.36f, 1f, 0.35f, 1.38f, -0.03f)
                lineToRelative(0.01f, -0.01f)
                curveToRelative(0.4f, -0.4f, 0.39f, -1.05f, -0.03f, -1.43f)
                lineToRelative(-3.22f, -2.99f)
                lineToRelative(3.35f, -3.77f)
                curveToRelative(0.35f, -0.39f, 0.33f, -0.99f, -0.04f, -1.36f)
                close()
            }
        }.build()
        return _LineAxis!!
    }

@Suppress("ObjectPropertyName")
private var _LineAxis: ImageVector? = null
