package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCircleLeft24: ImageVector
    get() {
        if (_ArrowCircleLeft24 != null) {
            return _ArrowCircleLeft24!!
        }
        _ArrowCircleLeft24 = ImageVector.Builder(
            name = "ArrowCircleLeft24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12.28f, 16.53f)
                lineToRelative(0.07f, -0.08f)
                curveToRelative(0.22f, -0.3f, 0.2f, -0.71f, -0.07f, -0.98f)
                lineToRelative(-2.72f, -2.72f)
                horizontalLineToRelative(6.79f)
                arcTo(0.75f, 0.75f, 0f, false, false, 17f, 12f)
                verticalLineToRelative(-0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.65f)
                horizontalLineToRelative(-6.7f)
                lineToRelative(2.73f, -2.72f)
                lineToRelative(0.07f, -0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.13f, -0.98f)
                lineToRelative(-4f, 4f)
                lineToRelative(-0.07f, 0.08f)
                curveToRelative(-0.22f, 0.3f, -0.2f, 0.71f, 0.07f, 0.98f)
                lineToRelative(4f, 4f)
                lineToRelative(0.08f, 0.07f)
                curveToRelative(0.3f, 0.22f, 0.71f, 0.2f, 0.98f, -0.07f)
                close()
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, -20f)
                close()
                moveToRelative(0f, 18.5f)
                arcToRelative(8.5f, 8.5f, 0f, true, true, 0f, -17f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 0f, 17f)
                close()
            }
        }.build()
        return _ArrowCircleLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleLeft24: ImageVector? = null
