package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextWrap20: ImageVector
    get() {
        if (_TextWrap20 != null) {
            return _TextWrap20!!
        }
        _TextWrap20 = ImageVector.Builder(
            name = "TextWrap20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(14.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(2.75f)
                arcTo(0.75f, 0.75f, 0f, false, true, 2f, 4.25f)
                close()
                moveToRelative(0f, 5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(13f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, 6.5f)
                horizontalLineToRelative(-3.4f)
                lineToRelative(0.23f, 0.27f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.16f, 0.96f)
                lineToRelative(-1.25f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -0.96f)
                lineToRelative(1.25f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.16f, 0.96f)
                lineToRelative(-0.23f, 0.27f)
                horizontalLineToRelative(3.4f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0f, -3.5f)
                horizontalLineToRelative(-13f)
                arcTo(0.75f, 0.75f, 0f, false, true, 2f, 9.25f)
                close()
                moveToRelative(0f, 5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _TextWrap20!!
    }

@Suppress("ObjectPropertyName")
private var _TextWrap20: ImageVector? = null
