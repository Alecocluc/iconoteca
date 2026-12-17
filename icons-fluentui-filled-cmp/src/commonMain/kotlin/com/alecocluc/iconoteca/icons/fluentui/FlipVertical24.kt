package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FlipVertical24: ImageVector
    get() {
        if (_FlipVertical24 != null) {
            return _FlipVertical24!!
        }
        _FlipVertical24 = ImageVector.Builder(
            name = "FlipVertical24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.55f, 2.16f)
                arcTo(1f, 1f, 0f, false, true, 20f, 3f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.4f, -1.92f)
                lineToRelative(16f, -7f)
                arcToRelative(1f, 1f, 0f, false, true, 0.95f, 0.08f)
                close()
                moveTo(7.78f, 9f)
                horizontalLineTo(18f)
                verticalLineTo(4.53f)
                lineTo(7.78f, 9f)
                close()
                moveTo(20f, 21.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, 0.45f)
                lineToRelative(-17f, -8f)
                arcTo(0.5f, 0.5f, 0f, false, true, 2.5f, 13f)
                horizontalLineToRelative(17f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(8f)
                close()
            }
        }.build()
        return _FlipVertical24!!
    }

@Suppress("ObjectPropertyName")
private var _FlipVertical24: ImageVector? = null
