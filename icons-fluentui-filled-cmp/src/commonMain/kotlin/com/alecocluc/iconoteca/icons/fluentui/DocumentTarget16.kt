package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentTarget16: ImageVector
    get() {
        if (_DocumentTarget16 != null) {
            return _DocumentTarget16!!
        }
        _DocumentTarget16 = ImageVector.Builder(
            name = "DocumentTarget16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 5f)
                horizontalLineToRelative(3.25f)
                lineTo(9f, 1.25f)
                verticalLineTo(4.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                close()
                moveToRelative(0f, 1f)
                arcTo(1.5f, 1.5f, 0f, false, true, 8f, 4.5f)
                verticalLineTo(1f)
                horizontalLineTo(4.5f)
                curveTo(3.67f, 1f, 3f, 1.67f, 3f, 2.5f)
                verticalLineToRelative(4.78f)
                lineToRelative(0.02f, -0.01f)
                arcTo(1.49f, 1.49f, 0f, false, true, 4.5f, 6f)
                arcToRelative(1.49f, 1.49f, 0f, false, true, 1.48f, 1.27f)
                arcToRelative(4.52f, 4.52f, 0f, false, true, 2.75f, 2.75f)
                arcTo(1.5f, 1.5f, 0f, false, true, 10f, 11.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.27f, 1.48f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.4f, 14.9f)
                lineToRelative(-0.13f, 0.1f)
                horizontalLineToRelative(4.24f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(6f)
                horizontalLineTo(9.5f)
                close()
                moveToRelative(-4.3f, 4.8f)
                arcToRelative(1f, 1f, 0f, false, false, -1.53f, 0.14f)
                arcToRelative(1f, 1f, 0f, false, false, 0.12f, 1.27f)
                arcToRelative(1f, 1f, 0f, false, false, 1.7f, -0.9f)
                arcToRelative(1f, 1f, 0f, false, false, -0.28f, -0.52f)
                close()
                moveToRelative(3.3f, 0.2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineToRelative(-0.55f)
                arcTo(3.49f, 3.49f, 0f, false, true, 5f, 14.95f)
                verticalLineToRelative(0.55f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-0.55f)
                arcTo(3.49f, 3.49f, 0f, false, true, 1.05f, 12f)
                horizontalLineTo(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                horizontalLineToRelative(0.55f)
                arcTo(3.49f, 3.49f, 0f, false, true, 4f, 8.05f)
                verticalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                verticalLineToRelative(0.55f)
                arcTo(3.49f, 3.49f, 0f, false, true, 7.95f, 11f)
                horizontalLineToRelative(0.55f)
                close()
                moveToRelative(-2.23f, 2.27f)
                arcToRelative(2.51f, 2.51f, 0f, false, false, 0.16f, -3.36f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -0.16f, 3.36f)
                close()
            }
        }.build()
        return _DocumentTarget16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentTarget16: ImageVector? = null
