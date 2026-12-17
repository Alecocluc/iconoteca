package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TargetEdit24: ImageVector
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
                lineToRelative(-5.5f, 5.5f)
                lineToRelative(-0.12f, 0.12f)
                horizontalLineTo(12f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                close()
                moveToRelative(6f, -4f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(0f, -4f)
                arcToRelative(8f, 8f, 0f, false, true, 7.95f, 7.09f)
                arcToRelative(3.3f, 3.3f, 0f, false, true, 2.02f, 0.16f)
                arcTo(10f, 10f, 0f, true, false, 11f, 21.95f)
                curveToRelative(0f, -0.18f, 0.02f, -0.36f, 0.06f, -0.54f)
                lineToRelative(0.36f, -1.43f)
                arcTo(8f, 8f, 0f, false, true, 12f, 4f)
                close()
                moveToRelative(7.1f, 8.67f)
                lineToRelative(-5.9f, 5.9f)
                curveToRelative(-0.35f, 0.34f, -0.6f, 0.78f, -0.71f, 1.25f)
                lineToRelative(-0.46f, 1.83f)
                curveToRelative(-0.2f, 0.8f, 0.52f, 1.52f, 1.32f, 1.32f)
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
