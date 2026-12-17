package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberSymbolDismiss20: ImageVector
    get() {
        if (_NumberSymbolDismiss20 != null) {
            return _NumberSymbolDismiss20!!
        }
        _NumberSymbolDismiss20 = ImageVector.Builder(
            name = "NumberSymbolDismiss20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.99f, 2.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.98f, -0.2f)
                lineTo(7.09f, 7f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(3.39f)
                lineToRelative(-0.8f, 4f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3.4f)
                lineTo(5f, 17.4f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.98f, 0.2f)
                lineToRelative(0.92f, -4.6f)
                horizontalLineToRelative(2.3f)
                curveToRelative(0.1f, -0.35f, 0.23f, -0.69f, 0.4f, -1f)
                horizontalLineTo(7.1f)
                lineToRelative(0.8f, -4f)
                horizontalLineToRelative(5.03f)
                lineToRelative(-0.27f, 1.31f)
                curveToRelative(0.34f, -0.12f, 0.7f, -0.2f, 1.08f, -0.26f)
                lineTo(13.96f, 8f)
                horizontalLineToRelative(3.54f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-3.33f)
                lineToRelative(0.9f, -4.39f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.98f, -0.2f)
                lineToRelative(-0.95f, 4.6f)
                horizontalLineTo(8.11f)
                lineToRelative(0.88f, -4.41f)
                close()
                moveTo(19f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 9f, 0f)
                close()
                moveToRelative(-2.65f, -1.15f)
                lineToRelative(-1.14f, 1.15f)
                lineToRelative(1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-1.15f, -1.14f)
                lineToRelative(-1.15f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(1.14f, -1.15f)
                lineToRelative(-1.14f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(1.15f, 1.14f)
                lineToRelative(1.15f, -1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                close()
            }
        }.build()
        return _NumberSymbolDismiss20!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSymbolDismiss20: ImageVector? = null
