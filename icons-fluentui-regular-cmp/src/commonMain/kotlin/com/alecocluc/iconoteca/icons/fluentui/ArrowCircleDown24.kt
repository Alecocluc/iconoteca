package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCircleDown24: ImageVector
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
                moveToRelative(16.53f, 11.72f)
                lineToRelative(-0.08f, -0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.98f, 0.07f)
                lineToRelative(-2.72f, 2.72f)
                verticalLineTo(7.65f)
                arcTo(0.75f, 0.75f, 0f, false, false, 12f, 7f)
                horizontalLineToRelative(-0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.65f, 0.75f)
                verticalLineToRelative(6.7f)
                lineToRelative(-2.72f, -2.73f)
                lineToRelative(-0.09f, -0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.97f, 1.13f)
                lineToRelative(4f, 4f)
                lineToRelative(0.08f, 0.07f)
                curveToRelative(0.3f, 0.22f, 0.71f, 0.2f, 0.98f, -0.07f)
                lineToRelative(4f, -4f)
                lineToRelative(0.07f, -0.08f)
                curveToRelative(0.22f, -0.3f, 0.2f, -0.71f, -0.07f, -0.98f)
                close()
                moveTo(2f, 12f)
                arcToRelative(10f, 10f, 0f, true, false, 20f, 0f)
                arcToRelative(10f, 10f, 0f, false, false, -20f, 0f)
                close()
                moveToRelative(18.5f, 0f)
                arcToRelative(8.5f, 8.5f, 0f, true, true, -17f, 0f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 17f, 0f)
                close()
            }
        }.build()
        return _ArrowCircleDown24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleDown24: ImageVector? = null
