package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Multiplier15x24: ImageVector
    get() {
        if (_Multiplier15x24 != null) {
            return _Multiplier15x24!!
        }
        _Multiplier15x24 = ImageVector.Builder(
            name = "Multiplier15x24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 7.9f)
                arcToRelative(1f, 1f, 0f, false, false, -1.85f, -0.52f)
                lineToRelative(-0.08f, 0.12f)
                curveToRelative(-0.4f, 0.67f, -0.84f, 1.4f, -2.08f, 2.14f)
                arcTo(1f, 1f, 0f, false, false, 3f, 11.36f)
                curveToRelative(0.38f, -0.23f, 0.7f, -0.46f, 0.99f, -0.69f)
                verticalLineTo(16f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(7.9f)
                close()
                moveToRelative(5f, -0.9f)
                arcToRelative(1f, 1f, 0f, false, false, -0.99f, 0.86f)
                lineToRelative(-0.5f, 3.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1.15f, 1.13f)
                lineToRelative(1.82f, -0.29f)
                arcToRelative(1.53f, 1.53f, 0f, true, true, 0.24f, 3.05f)
                horizontalLineToRelative(-0.28f)
                arcToRelative(1.8f, 1.8f, 0f, false, true, -1.2f, -0.45f)
                lineToRelative(-0.33f, -0.3f)
                arcTo(1f, 1f, 0f, true, false, 9.6f, 16f)
                lineToRelative(0.34f, 0.3f)
                curveToRelative(0.7f, 0.61f, 1.59f, 0.95f, 2.51f, 0.95f)
                horizontalLineToRelative(0.28f)
                arcToRelative(3.53f, 3.53f, 0f, true, false, -0.56f, -7.03f)
                lineToRelative(-0.48f, 0.08f)
                lineToRelative(0.19f, -1.3f)
                horizontalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(7.7f, 5.3f)
                arcToRelative(1f, 1f, 0f, true, false, -1.4f, 1.4f)
                lineToRelative(0.79f, 0.8f)
                lineToRelative(-0.8f, 0.8f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.4f)
                lineToRelative(0.79f, -0.79f)
                lineToRelative(0.8f, 0.8f)
                arcToRelative(1f, 1f, 0f, true, false, 1.4f, -1.42f)
                lineToRelative(-0.79f, -0.79f)
                lineToRelative(0.8f, -0.8f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, -1.4f)
                lineToRelative(-0.79f, 0.79f)
                lineToRelative(-0.8f, -0.8f)
                close()
                moveTo(8.5f, 16.24f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
            }
        }.build()
        return _Multiplier15x24!!
    }

@Suppress("ObjectPropertyName")
private var _Multiplier15x24: ImageVector? = null
