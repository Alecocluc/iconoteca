package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.KeyboardOff16: ImageVector
    get() {
        if (_KeyboardOff16 != null) {
            return _KeyboardOff16!!
        }
        _KeyboardOff16 = ImageVector.Builder(
            name = "KeyboardOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.15f, 1.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(13f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineTo(12.29f, 13f)
                horizontalLineTo(2.75f)
                curveTo(1.78f, 13f, 1f, 12.22f, 1f, 11.25f)
                verticalLineToRelative(-6.5f)
                curveToRelative(0f, -0.83f, 0.57f, -1.52f, 1.34f, -1.7f)
                lineToRelative(-1.2f, -1.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(13.25f, 3f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.45f, -0.17f, 0.86f, -0.46f, 1.17f)
                lineToRelative(-0.7f, -0.7f)
                curveToRelative(0.1f, -0.13f, 0.16f, -0.3f, 0.16f, -0.47f)
                verticalLineToRelative(-6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(6.12f)
                lineToRelative(-1f, -1f)
                horizontalLineToRelative(8.13f)
                close()
                moveTo(2.75f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(8.54f)
                lineToRelative(-1f, -1f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                horizontalLineToRelative(5.8f)
                lineToRelative(-6f, -6f)
                horizontalLineToRelative(-0.55f)
                close()
                moveToRelative(2.5f, 3.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(6f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(-8f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(6f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(3f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
            }
        }.build()
        return _KeyboardOff16!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardOff16: ImageVector? = null
