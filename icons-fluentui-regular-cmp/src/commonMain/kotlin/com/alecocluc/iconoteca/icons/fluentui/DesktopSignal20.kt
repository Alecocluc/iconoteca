package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DesktopSignal20: ImageVector
    get() {
        if (_DesktopSignal20 != null) {
            return _DesktopSignal20!!
        }
        _DesktopSignal20 = ImageVector.Builder(
            name = "DesktopSignal20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 1f)
                curveToRelative(-0.18f, 0f, -0.36f, 0f, -0.54f, 0.02f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.08f, 1f)
                lineTo(12f, 2f)
                arcToRelative(6f, 6f, 0f, false, true, 5.98f, 6.46f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0.08f)
                lineTo(19f, 8f)
                arcToRelative(7f, 7f, 0f, false, false, -7f, -7f)
                close()
                moveToRelative(0f, 2f)
                curveToRelative(-0.19f, 0f, -0.37f, 0.01f, -0.55f, 0.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.1f, 1f)
                lineTo(12f, 4f)
                arcToRelative(4f, 4f, 0f, false, true, 3.98f, 4.45f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.99f, 0.1f)
                arcTo(5f, 5f, 0f, false, false, 12f, 3f)
                close()
                moveToRelative(0f, 2f)
                curveToRelative(-0.2f, 0f, -0.4f, 0.02f, -0.6f, 0.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.2f, 0.98f)
                arcTo(2.01f, 2.01f, 0f, false, true, 14f, 8f)
                curveToRelative(0f, 0.14f, -0.01f, 0.27f, -0.04f, 0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.98f, 0.2f)
                arcTo(3.01f, 3.01f, 0f, false, false, 12f, 5f)
                close()
                moveToRelative(-1.92f, -3f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2f)
                horizontalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(13f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(3f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(9.92f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.52f, -0.3f)
                curveToRelative(-0.14f, 0.12f, -0.3f, 0.22f, -0.48f, 0.28f)
                verticalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(6.1f)
                curveToRelative(0.06f, -0.18f, 0.16f, -0.34f, 0.29f, -0.48f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.31f, -0.52f)
                close()
                moveTo(12f, 15f)
                verticalLineToRelative(2f)
                horizontalLineTo(8f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(1f, -7f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
            }
        }.build()
        return _DesktopSignal20!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopSignal20: ImageVector? = null
