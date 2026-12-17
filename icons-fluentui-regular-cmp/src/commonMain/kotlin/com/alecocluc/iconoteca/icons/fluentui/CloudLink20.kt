package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudLink20: ImageVector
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
                horizontalLineTo(5.1f)
                arcTo(3.34f, 3.34f, 0f, false, false, 2f, 11.62f)
                arcTo(3.33f, 3.33f, 0f, false, false, 5.28f, 15f)
                horizontalLineToRelative(4.06f)
                arcToRelative(3.48f, 3.48f, 0f, false, true, -0.3f, -1f)
                horizontalLineTo(5.28f)
                arcTo(2.33f, 2.33f, 0f, false, true, 3f, 11.62f)
                arcToRelative(2.33f, 2.33f, 0f, false, true, 2.28f, -2.37f)
                horizontalLineToRelative(0.07f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -0.9f)
                curveTo(6.55f, 6.32f, 7.89f, 5f, 10f, 5f)
                curveToRelative(2.1f, 0f, 3.45f, 1.32f, 3.65f, 3.35f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 0.9f)
                horizontalLineToRelative(0.07f)
                curveToRelative(0.65f, 0f, 1.25f, 0.29f, 1.67f, 0.75f)
                horizontalLineToRelative(0.11f)
                curveToRelative(0.42f, 0f, 0.83f, 0.07f, 1.2f, 0.21f)
                arcToRelative(3.28f, 3.28f, 0f, false, false, -2.98f, -1.96f)
                horizontalLineToRelative(-0.07f)
                close()
                moveTo(12.5f, 11f)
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
