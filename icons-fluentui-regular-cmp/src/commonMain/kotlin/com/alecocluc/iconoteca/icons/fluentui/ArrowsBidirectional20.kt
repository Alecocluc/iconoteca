package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowsBidirectional20: ImageVector
    get() {
        if (_ArrowsBidirectional20 != null) {
            return _ArrowsBidirectional20!!
        }
        _ArrowsBidirectional20 = ImageVector.Builder(
            name = "ArrowsBidirectional20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.68f, 5.03f)
                curveToRelative(0.2f, 0.08f, 0.32f, 0.26f, 0.32f, 0.47f)
                verticalLineTo(8f)
                horizontalLineToRelative(6f)
                verticalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.87f, -0.33f)
                lineToRelative(4f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.66f)
                lineToRelative(-4f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.87f, -0.33f)
                verticalLineTo(12f)
                horizontalLineTo(7f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.87f, 0.33f)
                lineToRelative(-4f, -4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.66f)
                lineToRelative(4f, -4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.55f, -0.14f)
                close()
                moveTo(3.17f, 10f)
                lineTo(6f, 13.18f)
                verticalLineTo(11.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1.68f)
                lineTo(16.83f, 10f)
                lineTo(14f, 6.82f)
                verticalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(6.82f)
                lineTo(3.17f, 10f)
                close()
            }
        }.build()
        return _ArrowsBidirectional20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsBidirectional20: ImageVector? = null
