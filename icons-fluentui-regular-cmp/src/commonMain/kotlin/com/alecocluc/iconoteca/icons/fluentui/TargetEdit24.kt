package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TargetEdit24: ImageVector
    get() {
        if (_TargetEdit24 != null) {
            return _TargetEdit24!!
        }
        _TargetEdit24 = ImageVector.Builder(
            name = "TargetEdit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 14f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(-6f, -2f)
                arcToRelative(6f, 6f, 0f, true, true, 11.99f, 0.37f)
                lineToRelative(-2.66f, 2.66f)
                arcTo(4.48f, 4.48f, 0f, false, false, 12f, 7.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 3.03f, 7.83f)
                lineToRelative(-2.54f, 2.53f)
                lineToRelative(-0.12f, 0.13f)
                horizontalLineTo(12f)
                arcTo(6f, 6f, 0f, false, true, 6f, 12f)
                close()
                moveToRelative(6f, -8.5f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 8.44f, 7.51f)
                arcToRelative(3.3f, 3.3f, 0f, false, true, 1.53f, 0.24f)
                arcTo(10f, 10f, 0f, true, false, 11f, 21.95f)
                curveToRelative(0f, -0.18f, 0.02f, -0.36f, 0.06f, -0.54f)
                lineToRelative(0.24f, -0.94f)
                arcTo(8.5f, 8.5f, 0f, false, true, 12f, 3.5f)
                close()
                moveToRelative(7.1f, 9.17f)
                lineToRelative(-5.9f, 5.9f)
                curveToRelative(-0.35f, 0.34f, -0.59f, 0.78f, -0.7f, 1.25f)
                lineToRelative(-0.47f, 1.83f)
                curveToRelative(-0.2f, 0.8f, 0.53f, 1.52f, 1.32f, 1.32f)
                lineToRelative(1.83f, -0.46f)
                curveToRelative(0.47f, -0.12f, 0.9f, -0.36f, 1.25f, -0.7f)
                lineToRelative(5.9f, -5.9f)
                arcToRelative(2.29f, 2.29f, 0f, false, false, -3.23f, -3.24f)
                close()
            }
        }.build()
        return _TargetEdit24!!
    }

@Suppress("ObjectPropertyName")
private var _TargetEdit24: ImageVector? = null
