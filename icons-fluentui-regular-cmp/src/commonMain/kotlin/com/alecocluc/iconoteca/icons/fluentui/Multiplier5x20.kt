package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Multiplier5x20: ImageVector
    get() {
        if (_Multiplier5x20 != null) {
            return _Multiplier5x20!!
        }
        _Multiplier5x20 = ImageVector.Builder(
            name = "Multiplier5x20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.46f)
                lineToRelative(-0.25f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.56f, 0.54f)
                lineToRelative(1.88f, -0.23f)
                arcTo(1.62f, 1.62f, 0f, true, true, 8.9f, 13f)
                horizontalLineToRelative(-0.36f)
                curveToRelative(-0.53f, 0f, -1.03f, -0.2f, -1.4f, -0.58f)
                lineToRelative(-0.28f, -0.27f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(0.27f, 0.28f)
                curveToRelative(0.56f, 0.56f, 1.32f, 0.87f, 2.1f, 0.87f)
                horizontalLineToRelative(0.36f)
                arcToRelative(2.62f, 2.62f, 0f, true, false, -0.3f, -5.22f)
                lineToRelative(-1.28f, 0.15f)
                lineTo(7.46f, 7f)
                horizontalLineToRelative(3.04f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(7f)
                close()
                moveToRelative(5.15f, 4.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineTo(14f, 11.29f)
                lineToRelative(1.15f, -1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineTo(14.71f, 12f)
                lineToRelative(1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(14f, 12.71f)
                lineToRelative(-1.15f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(13.29f, 12f)
                lineToRelative(-1.14f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(5f, 13.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
            }
        }.build()
        return _Multiplier5x20!!
    }

@Suppress("ObjectPropertyName")
private var _Multiplier5x20: ImageVector? = null
