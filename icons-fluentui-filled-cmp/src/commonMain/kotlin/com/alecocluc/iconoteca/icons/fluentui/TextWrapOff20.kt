package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextWrapOff20: ImageVector
    get() {
        if (_TextWrapOff20 != null) {
            return _TextWrapOff20!!
        }
        _TextWrapOff20 = ImageVector.Builder(
            name = "TextWrapOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.15f, 2.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(14.29f, 15f)
                horizontalLineToRelative(-1.94f)
                lineToRelative(0.23f, 0.27f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.16f, 0.96f)
                lineToRelative(-1.25f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -0.96f)
                lineToRelative(1.25f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.07f, -0.07f)
                lineTo(9.3f, 10f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(5.04f)
                lineTo(4.3f, 5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(0.04f)
                lineToRelative(-0.64f, -0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveToRelative(8.47f, 6.35f)
                horizontalLineToRelative(5.13f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 1.16f, 6.29f)
                lineToRelative(-1.29f, -1.29f)
                horizontalLineToRelative(0.13f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0f, -3.5f)
                horizontalLineToRelative(-3.63f)
                lineToRelative(-1.5f, -1.5f)
                close()
                moveTo(7.12f, 5f)
                lineToRelative(-1.5f, -1.5f)
                horizontalLineToRelative(11.63f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(7.12f)
                close()
                moveToRelative(-4.37f, 8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.5f)
                close()
            }
        }.build()
        return _TextWrapOff20!!
    }

@Suppress("ObjectPropertyName")
private var _TextWrapOff20: ImageVector? = null
