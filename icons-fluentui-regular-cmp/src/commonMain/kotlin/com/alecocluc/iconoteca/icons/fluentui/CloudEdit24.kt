package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudEdit24: ImageVector
    get() {
        if (_CloudEdit24 != null) {
            return _CloudEdit24!!
        }
        _CloudEdit24 = ImageVector.Builder(
            name = "CloudEdit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 5.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, 4.29f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, 0.71f)
                horizontalLineTo(6.5f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                horizontalLineToRelative(6.36f)
                lineToRelative(-0.37f, 0.36f)
                curveToRelative(-0.33f, 0.33f, -0.59f, 0.72f, -0.77f, 1.14f)
                horizontalLineTo(6.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.42f, -8.98f)
                arcToRelative(6f, 6f, 0f, false, true, 11.84f, 0f)
                curveToRelative(0.92f, 0.08f, 1.76f, 0.45f, 2.43f, 1f)
                curveToRelative(-0.6f, 0.07f, -1.2f, 0.3f, -1.7f, 0.7f)
                arcToRelative(3f, 3f, 0f, false, false, -1.15f, -0.22f)
                horizontalLineToRelative(-0.26f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, -0.71f)
                arcTo(4.5f, 4.5f, 0f, false, false, 12f, 5.5f)
                close()
                moveToRelative(7.1f, 6.17f)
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
        return _CloudEdit24!!
    }

@Suppress("ObjectPropertyName")
private var _CloudEdit24: ImageVector? = null
