package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowTrending16: ImageVector
    get() {
        if (_ArrowTrending16 != null) {
            return _ArrowTrending16!!
        }
        _ArrowTrending16 = ImageVector.Builder(
            name = "ArrowTrending16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 4f)
                horizontalLineToRelative(5.04f)
                lineToRelative(0.09f, 0.02f)
                lineToRelative(0.06f, 0.02f)
                lineToRelative(0.06f, 0.03f)
                lineToRelative(0.06f, 0.04f)
                lineToRelative(0.06f, 0.05f)
                lineToRelative(0.04f, 0.05f)
                lineToRelative(0.04f, 0.06f)
                lineToRelative(0.03f, 0.08f)
                lineToRelative(0.01f, 0.04f)
                lineToRelative(0.01f, 0.09f)
                verticalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.99f, 0.09f)
                verticalLineTo(5.7f)
                lineToRelative(-5.15f, 5.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.64f, 0.06f)
                lineToRelative(-0.07f, -0.06f)
                lineTo(5.5f, 9.21f)
                lineToRelative(-2.65f, 2.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.76f, -0.63f)
                lineToRelative(0.06f, -0.07f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.63f, -0.06f)
                lineToRelative(0.07f, 0.06f)
                lineTo(7.5f, 9.79f)
                lineTo(12.3f, 5f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.41f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _ArrowTrending16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTrending16: ImageVector? = null
