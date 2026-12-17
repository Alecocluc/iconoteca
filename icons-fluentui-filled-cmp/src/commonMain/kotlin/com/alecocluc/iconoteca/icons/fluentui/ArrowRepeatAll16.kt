package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowRepeatAll16: ImageVector
    get() {
        if (_ArrowRepeatAll16 != null) {
            return _ArrowRepeatAll16!!
        }
        _ArrowRepeatAll16 = ImageVector.Builder(
            name = "ArrowRepeatAll16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.75f, 5.51f)
                curveToRelative(0.26f, 0f, 0.48f, 0.13f, 0.62f, 0.33f)
                lineToRelative(0.04f, 0.06f)
                arcToRelative(4f, 4f, 0f, false, true, -3.2f, 6.1f)
                horizontalLineTo(7.54f)
                lineToRelative(0.73f, 0.72f)
                curveToRelative(0.26f, 0.27f, 0.29f, 0.68f, 0.07f, 0.98f)
                lineToRelative(-0.07f, 0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, 0.07f)
                lineToRelative(-0.08f, -0.07f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.08f, -0.98f)
                lineToRelative(0.08f, -0.08f)
                lineToRelative(2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.13f, 0.97f)
                lineToRelative(-0.07f, 0.09f)
                lineToRelative(-0.72f, 0.72f)
                horizontalLineTo(10f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.34f)
                verticalLineTo(8f)
                curveToRelative(0f, -0.5f, -0.14f, -0.96f, -0.4f, -1.34f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.64f, -1.14f)
                close()
                moveToRelative(-5.03f, -3.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -0.06f)
                lineToRelative(0.08f, 0.07f)
                lineToRelative(2f, 2f)
                lineToRelative(0.07f, 0.08f)
                curveToRelative(0.2f, 0.26f, 0.2f, 0.62f, 0.01f, 0.89f)
                lineToRelative(-0.08f, 0.09f)
                lineToRelative(-2f, 2f)
                lineToRelative(-0.08f, 0.07f)
                curveToRelative(-0.26f, 0.2f, -0.62f, 0.2f, -0.89f, 0.01f)
                lineToRelative(-0.09f, -0.08f)
                lineToRelative(-0.07f, -0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.01f, -0.88f)
                lineToRelative(0.08f, -0.1f)
                lineToRelative(0.72f, -0.72f)
                horizontalLineTo(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, 2.34f)
                verticalLineTo(8f)
                curveToRelative(0f, 0.42f, 0.1f, 0.82f, 0.29f, 1.17f)
                lineToRelative(0.1f, 0.18f)
                curveToRelative(0.07f, 0.11f, 0.11f, 0.24f, 0.11f, 0.38f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.39f, 0.4f)
                arcTo(4f, 4f, 0f, false, true, 5.8f, 4f)
                lineTo(6f, 4f)
                horizontalLineToRelative(2.44f)
                lineToRelative(-0.72f, -0.72f)
                lineToRelative(-0.07f, -0.09f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.07f, -0.97f)
                close()
            }
        }.build()
        return _ArrowRepeatAll16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRepeatAll16: ImageVector? = null
