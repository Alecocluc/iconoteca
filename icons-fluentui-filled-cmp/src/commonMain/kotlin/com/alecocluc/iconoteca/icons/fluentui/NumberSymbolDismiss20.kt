package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NumberSymbolDismiss20: ImageVector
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
                moveTo(8.99f, 2.88f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.48f, -0.26f)
                lineTo(6.84f, 6.5f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.83f)
                lineToRelative(-0.68f, 4f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.89f)
                lineTo(5f, 17.12f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.48f, 0.26f)
                lineToRelative(0.67f, -3.88f)
                horizontalLineTo(9.1f)
                curveToRelative(0.1f, -0.53f, 0.27f, -1.04f, 0.51f, -1.5f)
                horizontalLineTo(7.42f)
                lineToRelative(0.69f, -4f)
                horizontalLineToRelative(4.47f)
                lineToRelative(-0.24f, 1.44f)
                curveToRelative(0.5f, -0.21f, 1.03f, -0.35f, 1.59f, -0.41f)
                lineTo(14.11f, 8f)
                horizontalLineToRelative(3.14f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                horizontalLineToRelative(-2.88f)
                lineToRelative(0.62f, -3.62f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.48f, -0.26f)
                lineToRelative(-0.67f, 3.88f)
                horizontalLineTo(8.37f)
                lineToRelative(0.62f, -3.62f)
                close()
                moveTo(19f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.65f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-1.15f, 1.14f)
                lineToRelative(-1.15f, -1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.14f, 1.15f)
                lineToRelative(-1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.15f, -1.14f)
                lineToRelative(1.15f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-1.14f, -1.15f)
                lineToRelative(1.14f, -1.15f)
                close()
            }
        }.build()
        return _NumberSymbolDismiss20!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSymbolDismiss20: ImageVector? = null
