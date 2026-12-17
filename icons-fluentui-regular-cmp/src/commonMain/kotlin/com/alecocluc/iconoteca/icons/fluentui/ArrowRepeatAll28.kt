package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowRepeatAll28: ImageVector
    get() {
        if (_ArrowRepeatAll28 != null) {
            return _ArrowRepeatAll28!!
        }
        _ArrowRepeatAll28 = ImageVector.Builder(
            name = "ArrowRepeatAll28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.25f, 2.2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1f, 1.1f)
                lineTo(18.26f, 6f)
                horizontalLineTo(10f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                curveToRelative(0f, 1.84f, 0.63f, 3.54f, 1.67f, 4.9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.2f, -0.9f)
                arcToRelative(6.47f, 6.47f, 0f, false, true, -1.37f, -4f)
                arcTo(6.5f, 6.5f, 0f, false, true, 10f, 7.5f)
                horizontalLineToRelative(8f)
                curveToRelative(0.26f, 0f, 0.51f, 0.02f, 0.77f, 0.04f)
                lineToRelative(-3.52f, 3.15f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1f, 1.12f)
                lineTo(21f, 7.56f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.12f)
                lineTo(16.25f, 2.2f)
                close()
                moveTo(24.5f, 14f)
                arcToRelative(6.47f, 6.47f, 0f, false, false, -1.38f, -4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.2f, -0.9f)
                arcTo(8f, 8f, 0f, false, true, 18f, 22f)
                horizontalLineTo(9.76f)
                lineToRelative(3.02f, 2.7f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1f, 1.1f)
                lineToRelative(-4.75f, -4.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.12f)
                lineToRelative(4.75f, -4.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1f, 1.12f)
                lineToRelative(-3.52f, 3.15f)
                curveToRelative(0.25f, 0.03f, 0.5f, 0.04f, 0.75f, 0.04f)
                horizontalLineToRelative(8f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 6.5f, -6.5f)
                close()
            }
        }.build()
        return _ArrowRepeatAll28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRepeatAll28: ImageVector? = null
