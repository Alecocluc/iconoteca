package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClosedCaptionOff16: ImageVector
    get() {
        if (_ClosedCaptionOff16 != null) {
            return _ClosedCaptionOff16!!
        }
        _ClosedCaptionOff16 = ImageVector.Builder(
            name = "ClosedCaptionOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12.3f, 13f)
                lineToRelative(1.85f, 1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(2.5f, 3.21f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1f, 5.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3.5f, 13f)
                horizontalLineToRelative(8.8f)
                close()
                moveTo(5.81f, 6.53f)
                arcToRelative(0.79f, 0.79f, 0f, false, false, -0.2f, 0.07f)
                curveTo(5.34f, 6.74f, 5f, 7.14f, 5f, 8f)
                curveToRelative(0f, 0.86f, 0.34f, 1.26f, 0.62f, 1.4f)
                curveToRelative(0.3f, 0.15f, 0.68f, 0.1f, 0.93f, -0.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                arcToRelative(1.8f, 1.8f, 0f, false, true, -2.07f, 0.35f)
                curveTo(4.46f, 9.94f, 4f, 9.14f, 4f, 8f)
                curveToRelative(0f, -1.07f, 0.41f, -1.85f, 1.06f, -2.23f)
                lineToRelative(0.76f, 0.76f)
                close()
                moveToRelative(3.8f, 0.07f)
                arcToRelative(1f, 1f, 0f, false, false, -0.43f, 0.46f)
                lineToRelative(5.14f, 5.15f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15f, 10.5f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12.5f, 3f)
                horizontalLineTo(5.12f)
                lineToRelative(3.34f, 3.34f)
                arcToRelative(1.8f, 1.8f, 0f, false, true, 2.8f, -0.29f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, 0.7f)
                arcToRelative(0.8f, 0.8f, 0f, false, false, -0.93f, -0.15f)
                close()
            }
        }.build()
        return _ClosedCaptionOff16!!
    }

@Suppress("ObjectPropertyName")
private var _ClosedCaptionOff16: ImageVector? = null
