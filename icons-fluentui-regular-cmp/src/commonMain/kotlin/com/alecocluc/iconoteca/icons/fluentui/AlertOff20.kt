package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AlertOff20: ImageVector
    get() {
        if (_AlertOff20 != null) {
            return _AlertOff20!!
        }
        _AlertOff20 = ImageVector.Builder(
            name = "AlertOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 7.57f)
                curveToRelative(0.04f, -0.82f, 0.24f, -1.59f, 0.58f, -2.28f)
                lineTo(2.15f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(14.3f, 15f)
                horizontalLineToRelative(-1.8f)
                verticalLineToRelative(0.17f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                verticalLineTo(15f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -0.26f, -0.03f)
                lineToRelative(-0.13f, -0.04f)
                arcToRelative(1f, 1f, 0f, false, true, -0.6f, -1.05f)
                lineToRelative(0.02f, -0.13f)
                lineToRelative(0.05f, -0.13f)
                lineTo(4f, 11.4f)
                verticalLineTo(7.57f)
                close()
                moveTo(13.3f, 14f)
                lineTo(5.34f, 6.05f)
                arcToRelative(4.6f, 4.6f, 0f, false, false, -0.32f, 1.33f)
                lineTo(5f, 7.6f)
                verticalLineTo(11.5f)
                lineToRelative(-0.04f, 0.2f)
                lineTo(4f, 14f)
                horizontalLineToRelative(9.3f)
                close()
                moveToRelative(-1.8f, 1f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(0.14f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.36f, 1.34f)
                lineToRelative(0.14f, 0.01f)
                curveToRelative(0.78f, 0f, 1.42f, -0.6f, 1.5f, -1.36f)
                verticalLineTo(15f)
                close()
                moveToRelative(3.54f, -3.32f)
                lineToRelative(0.87f, 2.1f)
                lineToRelative(0.86f, 0.85f)
                curveToRelative(0.15f, -0.17f, 0.23f, -0.4f, 0.23f, -0.64f)
                verticalLineToRelative(-0.13f)
                lineToRelative(-0.02f, -0.08f)
                arcToRelative(1f, 1f, 0f, false, false, -0.06f, -0.17f)
                lineTo(16f, 11.4f)
                verticalLineTo(7.58f)
                lineToRelative(-0.02f, -0.22f)
                arcTo(5.92f, 5.92f, 0f, false, false, 10f, 2f)
                arcToRelative(6.1f, 6.1f, 0f, false, false, -4.21f, 1.66f)
                lineToRelative(0.7f, 0.71f)
                arcTo(5.1f, 5.1f, 0f, false, true, 10f, 3f)
                arcToRelative(4.9f, 4.9f, 0f, false, true, 5f, 4.6f)
                lineToRelative(0.01f, 0.21f)
                verticalLineToRelative(3.69f)
                lineToRelative(0.04f, 0.2f)
                close()
            }
        }.build()
        return _AlertOff20!!
    }

@Suppress("ObjectPropertyName")
private var _AlertOff20: ImageVector? = null
