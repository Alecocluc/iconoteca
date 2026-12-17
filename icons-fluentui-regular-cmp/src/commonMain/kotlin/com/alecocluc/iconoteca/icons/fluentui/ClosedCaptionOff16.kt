package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClosedCaptionOff16: ImageVector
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
                moveToRelative(-1f, -1f)
                horizontalLineTo(3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 10.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.76f, 0.57f, -1.4f, 1.3f, -1.49f)
                lineToRelative(1.76f, 1.76f)
                curveTo(4.4f, 6.15f, 4f, 6.93f, 4f, 8f)
                curveToRelative(0f, 1.14f, 0.46f, 1.94f, 1.18f, 2.3f)
                curveToRelative(0.7f, 0.34f, 1.52f, 0.2f, 2.07f, -0.35f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, -0.93f, 0.15f)
                curveTo(5.34f, 9.26f, 5f, 8.86f, 5f, 8f)
                curveToRelative(0f, -0.86f, 0.34f, -1.26f, 0.62f, -1.4f)
                arcToRelative(0.79f, 0.79f, 0f, false, true, 0.2f, -0.07f)
                lineTo(11.3f, 12f)
                close()
                moveTo(8.45f, 6.34f)
                lineToRelative(0.73f, 0.72f)
                arcToRelative(1f, 1f, 0f, false, true, 0.43f, -0.46f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 0.93f, 0.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                arcToRelative(1.8f, 1.8f, 0f, false, false, -2.07f, -0.35f)
                curveToRelative(-0.29f, 0.14f, -0.53f, 0.36f, -0.72f, 0.64f)
                close()
                moveTo(14f, 10.5f)
                curveToRelative(0f, 0.38f, -0.14f, 0.73f, -0.38f, 1f)
                lineToRelative(0.7f, 0.7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0.68f, -1.7f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12.5f, 3f)
                horizontalLineTo(5.12f)
                lineToRelative(1f, 1f)
                horizontalLineToRelative(6.38f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(5f)
                close()
            }
        }.build()
        return _ClosedCaptionOff16!!
    }

@Suppress("ObjectPropertyName")
private var _ClosedCaptionOff16: ImageVector? = null
