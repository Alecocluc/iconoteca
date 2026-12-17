package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowCircleDown24: ImageVector
    get() {
        if (_ArrowCircleDown24 != null) {
            return _ArrowCircleDown24!!
        }
        _ArrowCircleDown24 = ImageVector.Builder(
            name = "ArrowCircleDown24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 12f)
                arcToRelative(10f, 10f, 0f, true, false, 20f, 0f)
                arcToRelative(10f, 10f, 0f, false, false, -20f, 0f)
                close()
                moveToRelative(14.53f, -0.28f)
                curveToRelative(0.27f, 0.27f, 0.29f, 0.68f, 0.07f, 0.98f)
                lineToRelative(-0.07f, 0.08f)
                lineToRelative(-4f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, 0.07f)
                lineToRelative(-0.08f, -0.07f)
                lineToRelative(-4f, -4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.97f, -1.13f)
                lineToRelative(0.09f, 0.07f)
                lineToRelative(2.72f, 2.72f)
                verticalLineTo(7.75f)
                curveToRelative(0f, -0.38f, 0.28f, -0.7f, 0.65f, -0.74f)
                lineTo(12f, 7f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                verticalLineToRelative(0.1f)
                lineToRelative(0.01f, 6.69f)
                lineToRelative(2.72f, -2.72f)
                curveToRelative(0.27f, -0.27f, 0.68f, -0.3f, 0.98f, -0.07f)
                lineToRelative(0.08f, 0.07f)
                close()
            }
        }.build()
        return _ArrowCircleDown24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleDown24: ImageVector? = null
