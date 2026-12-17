package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowRepeatAll28: ImageVector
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
                moveTo(15.3f, 2.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                lineToRelative(4f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineToRelative(-4f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.4f)
                lineTo(17.58f, 8f)
                horizontalLineToRelative(-7.34f)
                arcToRelative(6.25f, 6.25f, 0f, false, false, -6.24f, 6f)
                arcToRelative(6.22f, 6.22f, 0f, false, false, 1.29f, 3.57f)
                arcToRelative(1f, 1f, 0f, true, true, -1.63f, 1.15f)
                arcTo(8.21f, 8.21f, 0f, false, true, 2f, 14f)
                curveToRelative(0.14f, -4.44f, 3.78f, -8f, 8.25f, -8f)
                horizontalLineToRelative(7.34f)
                lineToRelative(-2.3f, -2.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                close()
                moveTo(26f, 14f)
                arcToRelative(8.25f, 8.25f, 0f, false, true, -8.25f, 8f)
                horizontalLineTo(10.4f)
                lineToRelative(2.29f, 2.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.41f, 1.4f)
                lineToRelative(-4f, -4f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                lineToRelative(4f, -4f)
                arcToRelative(1f, 1f, 0f, false, true, 1.41f, 1.4f)
                lineTo(10.4f, 20f)
                horizontalLineToRelative(7.35f)
                arcToRelative(6.25f, 6.25f, 0f, false, false, 6.24f, -6f)
                arcToRelative(6.22f, 6.22f, 0f, false, false, -1.3f, -3.57f)
                horizontalLineToRelative(0.01f)
                arcToRelative(1f, 1f, 0f, true, true, 1.63f, -1.15f)
                arcTo(8.21f, 8.21f, 0f, false, true, 26f, 14f)
                close()
            }
        }.build()
        return _ArrowRepeatAll28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRepeatAll28: ImageVector? = null
