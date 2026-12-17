package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AlertOn20: ImageVector
    get() {
        if (_AlertOn20 != null) {
            return _AlertOn20!!
        }
        _AlertOn20 = ImageVector.Builder(
            name = "AlertOn20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.8f, 2.1f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.6f, 0.8f)
                lineToRelative(2f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.6f, -0.8f)
                lineToRelative(-2f, -1.5f)
                close()
                moveTo(1f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(1f)
                close()
                moveToRelative(9f, -5f)
                arcToRelative(5.92f, 5.92f, 0f, false, true, 5.98f, 5.35f)
                lineToRelative(0.02f, 0.23f)
                verticalLineTo(11.4f)
                lineToRelative(0.92f, 2.22f)
                arcToRelative(1f, 1f, 0f, false, true, 0.06f, 0.17f)
                lineToRelative(0.01f, 0.08f)
                lineToRelative(0.01f, 0.13f)
                arcToRelative(1f, 1f, 0f, false, true, -0.75f, 0.97f)
                lineToRelative(-0.11f, 0.02f)
                lineTo(16f, 15f)
                horizontalLineToRelative(-3.5f)
                verticalLineToRelative(0.16f)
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
                arcTo(5.9f, 5.9f, 0f, false, true, 10f, 2f)
                close()
                moveToRelative(1.5f, 13f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(0.14f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.36f, 1.35f)
                lineToRelative(0.14f, 0.01f)
                curveToRelative(0.78f, 0f, 1.42f, -0.6f, 1.5f, -1.36f)
                verticalLineTo(15f)
                close()
                moveTo(10f, 3f)
                arcToRelative(4.9f, 4.9f, 0f, false, false, -4.98f, 4.38f)
                lineTo(5f, 7.6f)
                verticalLineTo(11.5f)
                lineToRelative(-0.04f, 0.2f)
                lineTo(4f, 14f)
                horizontalLineToRelative(12f)
                lineToRelative(-0.96f, -2.3f)
                lineToRelative(-0.04f, -0.2f)
                verticalLineTo(7.61f)
                arcTo(4.9f, 4.9f, 0f, false, false, 10f, 3f)
                close()
                moveToRelative(8.9f, -0.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.1f)
                lineToRelative(-2f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.6f, 0.8f)
                lineToRelative(2f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.1f, -0.7f)
                close()
                moveToRelative(0.6f, 5.3f)
                arcTo(0.5f, 0.5f, 0f, false, false, 19f, 7f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(19f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _AlertOn20!!
    }

@Suppress("ObjectPropertyName")
private var _AlertOn20: ImageVector? = null
