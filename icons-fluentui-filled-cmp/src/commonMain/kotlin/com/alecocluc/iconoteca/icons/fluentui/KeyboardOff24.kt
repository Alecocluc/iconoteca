package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.KeyboardOff24: ImageVector
    get() {
        if (_KeyboardOff24 != null) {
            return _KeyboardOff24!!
        }
        _KeyboardOff24 = ImageVector.Builder(
            name = "KeyboardOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.22f, 2.22f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(18.5f, 18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineTo(17.94f, 19f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 19f, 2f, 18f, 2f, 16.75f)
                verticalLineToRelative(-9.5f)
                curveToRelative(0f, -1.14f, 0.85f, -2.09f, 1.96f, -2.23f)
                lineTo(2.22f, 3.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveTo(19.75f, 5f)
                curveTo(20.99f, 5f, 22f, 6f, 22f, 7.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.58f, -0.22f, 1.1f, -0.57f, 1.5f)
                lineToRelative(-5.33f, -5.33f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -0.92f)
                arcToRelative(1f, 1f, 0f, true, false, -1.92f, 0.4f)
                lineToRelative(-2.8f, -2.8f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.4f)
                lineTo(8.19f, 5f)
                horizontalLineToRelative(11.57f)
                close()
                moveToRelative(-13f, 9.5f)
                horizontalLineToRelative(-0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(8.29f)
                lineToRelative(-1.5f, -1.5f)
                horizontalLineTo(6.75f)
                close()
                moveTo(7.5f, 11f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(2.55f, 0.11f)
                arcToRelative(1f, 1f, 0f, true, false, 1.34f, 1.34f)
                lineToRelative(-1.34f, -1.34f)
                close()
                moveTo(6f, 8f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(9f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(3f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
            }
        }.build()
        return _KeyboardOff24!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardOff24: ImageVector? = null
