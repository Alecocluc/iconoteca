package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowRepeatAll20: ImageVector
    get() {
        if (_ArrowRepeatAll20 != null) {
            return _ArrowRepeatAll20!!
        }
        _ArrowRepeatAll20 = ImageVector.Builder(
            name = "ArrowRepeatAll20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.75f, 6.01f)
                curveToRelative(0.18f, 0f, 0.34f, 0.06f, 0.47f, 0.17f)
                arcToRelative(5f, 5f, 0f, false, true, -3f, 8.82f)
                horizontalLineTo(8.56f)
                lineToRelative(1.22f, 1.22f)
                curveToRelative(0.27f, 0.27f, 0.3f, 0.68f, 0.07f, 0.98f)
                lineToRelative(-0.07f, 0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, 0.07f)
                lineToRelative(-0.08f, -0.07f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.07f, -0.98f)
                lineToRelative(0.07f, -0.08f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.13f, 0.98f)
                lineToRelative(-0.07f, 0.08f)
                lineToRelative(-1.22f, 1.22f)
                horizontalLineTo(13f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.3f)
                verticalLineTo(10f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -1.26f, -2.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.5f, -1.3f)
                close()
                moveToRelative(-5.53f, -3.29f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -0.07f)
                lineToRelative(0.08f, 0.07f)
                lineToRelative(2.5f, 2.5f)
                lineToRelative(0.07f, 0.08f)
                curveToRelative(0.2f, 0.26f, 0.2f, 0.62f, 0.01f, 0.89f)
                lineToRelative(-0.08f, 0.09f)
                lineToRelative(-2.5f, 2.5f)
                lineToRelative(-0.08f, 0.07f)
                curveToRelative(-0.26f, 0.2f, -0.62f, 0.2f, -0.89f, 0.01f)
                lineToRelative(-0.09f, -0.08f)
                lineToRelative(-0.07f, -0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.01f, -0.89f)
                lineToRelative(0.08f, -0.09f)
                lineToRelative(1.22f, -1.22f)
                horizontalLineTo(7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.5f, 3.3f)
                verticalLineToRelative(0.2f)
                curveToRelative(0f, 1.08f, 0.49f, 2.05f, 1.26f, 2.7f)
                curveToRelative(0.15f, 0.13f, 0.24f, 0.32f, 0.24f, 0.54f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.25f, 0.56f)
                arcTo(5f, 5f, 0f, false, true, 6.78f, 5f)
                horizontalLineToRelative(4.66f)
                lineToRelative(-1.22f, -1.22f)
                lineToRelative(-0.07f, -0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.07f, -0.98f)
                close()
            }
        }.build()
        return _ArrowRepeatAll20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRepeatAll20: ImageVector? = null
