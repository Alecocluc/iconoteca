package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FlipVertical16: ImageVector
    get() {
        if (_FlipVertical16 != null) {
            return _FlipVertical16!!
        }
        _FlipVertical16 = ImageVector.Builder(
            name = "FlipVertical16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.76f, 1.07f)
                curveToRelative(0.15f, 0.1f, 0.24f, 0.26f, 0.24f, 0.43f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.22f, -0.95f)
                lineToRelative(10f, -5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.48f, 0.02f)
                close()
                moveTo(4.62f, 6f)
                horizontalLineTo(12f)
                verticalLineTo(2.3f)
                lineTo(4.62f, 6f)
                close()
                moveTo(13f, 14.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.72f, 0.45f)
                lineToRelative(-10f, -5f)
                arcTo(0.5f, 0.5f, 0f, false, true, 2.5f, 9f)
                horizontalLineToRelative(10f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(5f)
                close()
            }
        }.build()
        return _FlipVertical16!!
    }

@Suppress("ObjectPropertyName")
private var _FlipVertical16: ImageVector? = null
