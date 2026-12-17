package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SendClock32: ImageVector
    get() {
        if (_SendClock32 != null) {
            return _SendClock32!!
        }
        _SendClock32 = ImageVector.Builder(
            name = "SendClock32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.18f, 2.16f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.1f, 1.8f)
                lineToRelative(2.85f, 8.89f)
                arcToRelative(1f, 1f, 0f, false, false, 0.8f, 0.68f)
                lineToRelative(11.86f, 1.98f)
                curveToRelative(0.1f, 0.01f, 0.19f, 0.06f, 0.25f, 0.11f)
                arcToRelative(8.96f, 8.96f, 0f, false, true, 11.82f, 1.33f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.49f, -2.3f)
                lineToRelative(-25f, -12.49f)
                close()
                moveToRelative(1.54f, 16.31f)
                lineToRelative(10.9f, -1.81f)
                arcToRelative(8.97f, 8.97f, 0f, false, false, -2.43f, 8.17f)
                lineToRelative(-10.01f, 5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.1f, -1.8f)
                lineToRelative(2.86f, -8.88f)
                arcToRelative(1f, 1f, 0f, false, true, 0.78f, -0.68f)
                close()
                moveTo(23f, 30.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, -15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, 15f)
                close()
                moveTo(22.75f, 18f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(23.5f)
                verticalLineToRelative(-3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _SendClock32!!
    }

@Suppress("ObjectPropertyName")
private var _SendClock32: ImageVector? = null
