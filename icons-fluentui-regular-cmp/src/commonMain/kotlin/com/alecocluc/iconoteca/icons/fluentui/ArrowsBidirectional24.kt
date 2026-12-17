package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowsBidirectional24: ImageVector
    get() {
        if (_ArrowsBidirectional24 != null) {
            return _ArrowsBidirectional24!!
        }
        _ArrowsBidirectional24 = ImageVector.Builder(
            name = "ArrowsBidirectional24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 9f)
                horizontalLineTo(9f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -0.66f, -0.78f, -1f, -1.26f, -0.54f)
                lineToRelative(-5.5f, 5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.08f)
                lineToRelative(5.5f, 5.25f)
                lineToRelative(0.08f, 0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.19f, -0.61f)
                verticalLineTo(15f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2.25f)
                curveToRelative(0f, 0.66f, 0.78f, 1f, 1.26f, 0.54f)
                lineToRelative(5.5f, -5.25f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.79f, 0f, -1.08f)
                lineToRelative(-5.5f, -5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.27f, 0.54f)
                verticalLineTo(9f)
                close()
                moveTo(3.84f, 12f)
                lineTo(7.5f, 8.5f)
                verticalLineToRelative(1.25f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.76f, 0.75f)
                horizontalLineToRelative(7.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.64f, -0.75f)
                verticalLineTo(8.5f)
                lineToRelative(3.66f, 3.5f)
                lineToRelative(-3.66f, 3.5f)
                verticalLineToRelative(-1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-7.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.64f, 0.75f)
                verticalLineToRelative(1.25f)
                lineTo(3.83f, 12f)
                close()
            }
        }.build()
        return _ArrowsBidirectional24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsBidirectional24: ImageVector? = null
