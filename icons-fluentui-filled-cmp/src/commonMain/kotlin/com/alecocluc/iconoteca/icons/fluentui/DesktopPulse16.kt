package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DesktopPulse16: ImageVector
    get() {
        if (_DesktopPulse16 != null) {
            return _DesktopPulse16!!
        }
        _DesktopPulse16 = ImageVector.Builder(
            name = "DesktopPulse16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2.07f)
                lineToRelative(-0.59f, -1.17f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.68f, 0f)
                lineToRelative(-0.5f, 1.01f)
                lineToRelative(-0.77f, -1.9f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.73f, -0.11f)
                lineTo(3.57f, 6f)
                horizontalLineTo(2f)
                verticalLineTo(4f)
                close()
                moveToRelative(9f, 5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(6f)
                verticalLineToRelative(-1f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(9f)
                horizontalLineToRelative(2.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.34f, -0.83f)
                verticalLineToRelative(-0.01f)
                lineToRelative(0.77f, 1.9f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.73f, 0.11f)
                lineToRelative(0.74f, -1.48f)
                curveToRelative(0.26f, 0.2f, 0.58f, 0.31f, 0.92f, 0.31f)
                close()
                moveToRelative(-2f, 4f)
                verticalLineToRelative(-1f)
                horizontalLineTo(7f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                close()
                moveTo(6.46f, 4.32f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.9f, -0.03f)
                lineTo(4.18f, 7f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.45f, -0.28f)
                lineToRelative(1f, -2f)
                lineToRelative(1.59f, 3.97f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.9f, 0.03f)
                lineTo(10f, 6.62f)
                lineToRelative(0.55f, 1.1f)
                arcTo(0.5f, 0.5f, 0f, false, false, 11f, 8f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2.2f)
                lineToRelative(-0.85f, -1.72f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.9f, 0f)
                lineToRelative(-1.5f, 3f)
                lineToRelative(-1.59f, -3.97f)
                close()
            }
        }.build()
        return _DesktopPulse16!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopPulse16: ImageVector? = null
