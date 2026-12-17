package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CloudLink20: ImageVector
    get() {
        if (_CloudLink20 != null) {
            return _CloudLink20!!
        }
        _CloudLink20 = ImageVector.Builder(
            name = "CloudLink20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.65f, 8.25f)
                curveTo(14.4f, 5.92f, 12.82f, 4f, 10f, 4f)
                curveTo(7.18f, 4f, 5.59f, 5.9f, 5.35f, 8.25f)
                horizontalLineToRelative(-0.07f)
                arcTo(3.33f, 3.33f, 0f, false, false, 2f, 11.62f)
                arcTo(3.33f, 3.33f, 0f, false, false, 5.28f, 15f)
                horizontalLineToRelative(3.76f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.46f, -4f)
                horizontalLineToRelative(4f)
                curveToRelative(0.53f, 0f, 1.04f, 0.12f, 1.49f, 0.33f)
                arcToRelative(3.32f, 3.32f, 0f, false, false, -3.27f, -3.08f)
                horizontalLineToRelative(-0.07f)
                close()
                moveTo(12.5f, 12f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.5f)
                close()
                moveToRelative(3.5f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineTo(16f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                horizontalLineTo(16f)
                close()
                moveToRelative(-3.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                close()
            }
        }.build()
        return _CloudLink20!!
    }

@Suppress("ObjectPropertyName")
private var _CloudLink20: ImageVector? = null
