package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BeakerEdit24: ImageVector
    get() {
        if (_BeakerEdit24 != null) {
            return _BeakerEdit24!!
        }
        _BeakerEdit24 = ImageVector.Builder(
            name = "BeakerEdit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 3.5f)
                verticalLineToRelative(6.24f)
                curveToRelative(0f, 0.37f, -0.1f, 0.74f, -0.27f, 1.07f)
                lineTo(5.53f, 13f)
                horizontalLineToRelative(8.93f)
                lineToRelative(-1.19f, -2.19f)
                curveToRelative(-0.18f, -0.33f, -0.27f, -0.7f, -0.27f, -1.07f)
                verticalLineTo(3.5f)
                horizontalLineToRelative(1f)
                arcTo(0.75f, 0.75f, 0f, false, false, 14f, 2f)
                horizontalLineTo(6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1f)
                close()
                moveToRelative(8.27f, 11f)
                horizontalLineTo(4.73f)
                lineToRelative(-1.59f, 2.91f)
                arcTo(1.75f, 1.75f, 0f, false, false, 4.68f, 20f)
                horizontalLineToRelative(6.74f)
                lineToRelative(0.1f, -0.42f)
                curveToRelative(0.16f, -0.65f, 0.5f, -1.24f, 0.97f, -1.72f)
                lineToRelative(2.99f, -2.98f)
                lineToRelative(-0.2f, -0.38f)
                close()
                moveToRelative(3.83f, -1.83f)
                lineToRelative(-5.9f, 5.9f)
                curveToRelative(-0.35f, 0.35f, -0.6f, 0.78f, -0.7f, 1.25f)
                lineToRelative(-0.47f, 1.83f)
                curveToRelative(-0.2f, 0.8f, 0.53f, 1.52f, 1.32f, 1.32f)
                lineToRelative(1.83f, -0.46f)
                curveToRelative(0.47f, -0.12f, 0.9f, -0.36f, 1.25f, -0.7f)
                lineToRelative(5.9f, -5.9f)
                arcToRelative(2.29f, 2.29f, 0f, false, false, -3.23f, -3.24f)
                close()
            }
        }.build()
        return _BeakerEdit24!!
    }

@Suppress("ObjectPropertyName")
private var _BeakerEdit24: ImageVector? = null
