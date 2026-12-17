package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Temperature24: ImageVector
    get() {
        if (_Temperature24 != null) {
            return _Temperature24!!
        }
        _Temperature24 = ImageVector.Builder(
            name = "Temperature24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 3.8f)
                verticalLineTo(12.73f)
                lineToRelative(0.06f, 0.06f)
                curveToRelative(0.8f, 0.86f, 1.3f, 1.97f, 1.41f, 3.16f)
                lineToRelative(0.02f, 0.27f)
                lineToRelative(0.01f, 0.28f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -9.73f, -3.51f)
                lineToRelative(0.17f, -0.2f)
                lineToRelative(0.06f, -0.06f)
                verticalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, true, 3.6f, -3.98f)
                lineToRelative(0.2f, -0.02f)
                horizontalLineToRelative(0.2f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 1.85f)
                verticalLineToRelative(7.75f)
                lineToRelative(-0.33f, 0.3f)
                arcTo(3.49f, 3.49f, 0f, false, false, 12f, 20f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 2.49f, -5.96f)
                lineToRelative(-0.16f, -0.15f)
                lineToRelative(-0.33f, -0.3f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
                moveToRelative(0f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(5.2f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -2f, 0f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
        }.build()
        return _Temperature24!!
    }

@Suppress("ObjectPropertyName")
private var _Temperature24: ImageVector? = null
