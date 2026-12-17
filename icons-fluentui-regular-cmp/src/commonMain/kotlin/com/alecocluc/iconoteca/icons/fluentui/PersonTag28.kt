package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonTag28: ImageVector
    get() {
        if (_PersonTag28 != null) {
            return _PersonTag28!!
        }
        _PersonTag28 = ImageVector.Builder(
            name = "PersonTag28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.22f, 25.15f)
                curveToRelative(-1.5f, 0.54f, -3.27f, 0.85f, -5.22f, 0.85f)
                curveToRelative(-5.79f, 0f, -10f, -2.57f, -10f, -6.29f)
                verticalLineTo(19f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(5f)
                curveToRelative(-0.78f, 0f, -1.42f, 0.6f, -1.5f, 1.36f)
                verticalLineToRelative(0.85f)
                curveToRelative(0f, 2.68f, 3.39f, 4.79f, 8.5f, 4.79f)
                curveToRelative(1.5f, 0f, 2.86f, -0.2f, 4.04f, -0.54f)
                lineToRelative(1.18f, 1.19f)
                close()
                moveToRelative(-2.13f, -12f)
                arcToRelative(3f, 3f, 0f, false, false, -0.83f, 0.41f)
                arcToRelative(6f, 6f, 0f, true, true, 0.83f, -0.42f)
                close()
                moveTo(7.5f, 8f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -9f, 0f)
                close()
                moveToRelative(6.5f, 8f)
                verticalLineToRelative(3.68f)
                arcToRelative(2f, 2f, 0f, false, false, 0.59f, 1.41f)
                lineToRelative(5.32f, 5.32f)
                arcToRelative(2f, 2f, 0f, false, false, 2.83f, 0f)
                lineToRelative(3.67f, -3.67f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -2.83f)
                lineTo(21.1f, 14.6f)
                arcToRelative(2f, 2f, 0f, false, false, -1.41f, -0.59f)
                horizontalLineTo(16f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                close()
                moveToRelative(3f, 2f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
            }
        }.build()
        return _PersonTag28!!
    }

@Suppress("ObjectPropertyName")
private var _PersonTag28: ImageVector? = null
