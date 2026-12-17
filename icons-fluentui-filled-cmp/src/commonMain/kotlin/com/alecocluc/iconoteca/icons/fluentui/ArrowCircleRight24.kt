package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowCircleRight24: ImageVector
    get() {
        if (_ArrowCircleRight24 != null) {
            return _ArrowCircleRight24!!
        }
        _ArrowCircleRight24 = ImageVector.Builder(
            name = "ArrowCircleRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, true, true, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, -20f)
                close()
                moveToRelative(0.78f, 5.47f)
                lineToRelative(-0.08f, -0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.89f, -0.01f)
                lineToRelative(-0.09f, 0.08f)
                lineToRelative(-0.07f, 0.08f)
                curveToRelative(-0.2f, 0.26f, -0.2f, 0.62f, 0f, 0.89f)
                lineToRelative(0.07f, 0.09f)
                lineToRelative(2.72f, 2.72f)
                horizontalLineTo(7.65f)
                curveToRelative(-0.33f, 0.05f, -0.6f, 0.31f, -0.64f, 0.65f)
                lineTo(7f, 12f)
                verticalLineToRelative(0.1f)
                curveToRelative(0.05f, 0.33f, 0.32f, 0.6f, 0.65f, 0.64f)
                horizontalLineToRelative(6.79f)
                lineToRelative(-2.72f, 2.73f)
                lineToRelative(-0.07f, 0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.05f, 1.05f)
                lineToRelative(0.08f, -0.07f)
                lineToRelative(4f, -4f)
                lineToRelative(0.07f, -0.08f)
                curveToRelative(0.2f, -0.26f, 0.2f, -0.62f, 0.01f, -0.89f)
                lineToRelative(-0.08f, -0.09f)
                lineToRelative(-4f, -4f)
                lineToRelative(-0.08f, -0.07f)
                lineToRelative(0.08f, 0.07f)
                close()
            }
        }.build()
        return _ArrowCircleRight24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleRight24: ImageVector? = null
