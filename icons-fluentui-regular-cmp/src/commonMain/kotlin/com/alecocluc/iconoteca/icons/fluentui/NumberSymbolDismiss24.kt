package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberSymbolDismiss24: ImageVector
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
                moveTo(10.99f, 2.89f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.48f, -0.28f)
                lineTo(8.5f, 8f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                horizontalLineToRelative(4.46f)
                lineToRelative(-0.95f, 5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.23f)
                lineToRelative(-0.97f, 5.11f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.48f, 0.28f)
                lineTo(8.5f, 16f)
                horizontalLineToRelative(2.66f)
                curveToRelative(0.13f, -0.52f, 0.32f, -1.02f, 0.56f, -1.5f)
                horizontalLineTo(8.8f)
                lineToRelative(0.95f, -5f)
                horizontalLineToRelative(5.47f)
                lineToRelative(-0.4f, 2.09f)
                curveToRelative(0.52f, -0.23f, 1.06f, -0.4f, 1.63f, -0.5f)
                lineToRelative(0.3f, -1.59f)
                horizontalLineToRelative(4.51f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                horizontalLineToRelative(-4.23f)
                lineTo(18f, 2.9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.48f, -0.28f)
                lineTo(15.5f, 8f)
                horizontalLineToRelative(-5.47f)
                lineTo(11f, 2.9f)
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
