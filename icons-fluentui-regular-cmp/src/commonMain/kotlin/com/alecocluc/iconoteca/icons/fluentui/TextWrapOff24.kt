package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextWrapOff24: ImageVector
    get() {
        if (_TextWrapOff24 != null) {
            return _TextWrapOff24!!
        }
        _TextWrapOff24 = ImageVector.Builder(
            name = "TextWrapOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineTo(3.94f, 5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.69f)
                lineToRelative(5f, 5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(9.19f)
                lineToRelative(3.03f, 3.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.19f)
                lineToRelative(-2f, 2f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(2f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-0.72f, -0.72f)
                horizontalLineToRelative(3.88f)
                lineToRelative(2.28f, 2.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveTo(16.94f, 18f)
                horizontalLineToRelative(-2.38f)
                lineToRelative(0.72f, -0.72f)
                curveToRelative(0.2f, -0.2f, 0.27f, -0.5f, 0.19f, -0.75f)
                lineTo(16.94f, 18f)
                close()
                moveTo(19f, 11.5f)
                horizontalLineToRelative(-4.32f)
                lineToRelative(1.5f, 1.5f)
                horizontalLineTo(19f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.6f, 4.42f)
                lineToRelative(1.06f, 1.06f)
                arcTo(3.99f, 3.99f, 0f, false, false, 19f, 11.5f)
                close()
                moveTo(8.18f, 5f)
                lineToRelative(1.5f, 1.5f)
                horizontalLineToRelative(11.57f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(8.18f)
                close()
                moveTo(2f, 18.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _TextWrapOff24!!
    }

@Suppress("ObjectPropertyName")
private var _TextWrapOff24: ImageVector? = null
