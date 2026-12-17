package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EqualOff12: ImageVector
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
                lineTo(2.79f, 3.5f)
                horizontalLineToRelative(-0.54f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.04f)
                lineToRelative(2f, 2f)
                horizontalLineTo(2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(5.54f)
                lineToRelative(2.36f, 2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-9f, -9f)
                close()
                moveTo(9.12f, 7f)
                lineToRelative(1.22f, 1.22f)
                curveToRelative(0.1f, -0.13f, 0.16f, -0.3f, 0.16f, -0.47f)
                arcTo(0.75f, 0.75f, 0f, false, false, 9.75f, 7f)
                horizontalLineToRelative(-0.63f)
                close()
                moveToRelative(-3.5f, -3.5f)
                lineTo(7.12f, 5f)
                horizontalLineToRelative(2.63f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(5.62f)
                close()
            }
        }.build()
        return _EqualOff12!!
    }

@Suppress("ObjectPropertyName")
private var _EqualOff12: ImageVector? = null
