package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EqualOff12: ImageVector
    get() {
        if (_EqualOff12 != null) {
            return _EqualOff12!!
        }
        _EqualOff12 = ImageVector.Builder(
            name = "EqualOff12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.85f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(3.29f, 4f)
                horizontalLineTo(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2.3f)
                lineToRelative(2f, 2f)
                horizontalLineTo(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5.3f)
                lineToRelative(2.85f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-9f, -9f)
                close()
                moveTo(9.12f, 7f)
                lineToRelative(0.99f, 0.99f)
                arcTo(0.5f, 0.5f, 0f, false, false, 10f, 7f)
                horizontalLineToRelative(-0.88f)
                close()
                moveToRelative(-3f, -3f)
                lineToRelative(1f, 1f)
                horizontalLineTo(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6.12f)
                close()
            }
        }.build()
        return _EqualOff12!!
    }

@Suppress("ObjectPropertyName")
private var _EqualOff12: ImageVector? = null
