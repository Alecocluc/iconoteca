package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NumberSymbolDismiss24: ImageVector
    get() {
        if (_NumberSymbolDismiss24 != null) {
            return _NumberSymbolDismiss24!!
        }
        _NumberSymbolDismiss24 = ImageVector.Builder(
            name = "NumberSymbolDismiss24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.98f, 3.16f)
                arcToRelative(1f, 1f, 0f, false, false, -1.97f, -0.32f)
                lineTo(8.15f, 8f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(3.82f)
                lineToRelative(-0.67f, 4f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(3.82f)
                lineTo(6f, 20.84f)
                arcToRelative(1f, 1f, 0f, true, false, 1.97f, 0.32f)
                lineTo(8.84f, 16f)
                horizontalLineToRelative(2.33f)
                curveToRelative(0.18f, -0.72f, 0.47f, -1.4f, 0.85f, -2f)
                horizontalLineTo(9.18f)
                lineToRelative(0.67f, -4f)
                horizontalLineToRelative(4.97f)
                lineToRelative(-0.29f, 1.71f)
                arcToRelative(6.46f, 6.46f, 0f, false, true, 2.14f, -0.66f)
                lineToRelative(0.18f, -1.06f)
                horizontalLineTo(21f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                horizontalLineToRelative(-3.82f)
                lineToRelative(0.8f, -4.83f)
                arcToRelative(1f, 1f, 0f, true, false, -1.97f, -0.32f)
                lineToRelative(-0.86f, 5.15f)
                horizontalLineToRelative(-4.97f)
                lineToRelative(0.8f, -4.83f)
                close()
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-7.15f, -2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.64f, 1.65f)
                lineToRelative(-1.64f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.65f, -1.64f)
                lineToRelative(1.65f, 1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-1.64f, -1.65f)
                lineToRelative(1.64f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-1.65f, 1.64f)
                lineToRelative(-1.65f, -1.64f)
                close()
            }
        }.build()
        return _NumberSymbolDismiss24!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSymbolDismiss24: ImageVector? = null
