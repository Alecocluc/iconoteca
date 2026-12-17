package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextFontSize24: ImageVector
    get() {
        if (_TextFontSize24 != null) {
            return _TextFontSize24!!
        }
        _TextFontSize24 = ImageVector.Builder(
            name = "TextFontSize24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.21f, 17.11f)
                lineTo(15.04f, 3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.37f, -0.11f)
                lineToRelative(0.05f, 0.1f)
                lineTo(21.96f, 19f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.38f, 0.6f)
                lineToRelative(-0.04f, -0.1f)
                lineToRelative(-1.6f, -4.5f)
                horizontalLineToRelative(-6.39f)
                lineToRelative(-1.58f, 4.45f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.35f, 0.45f)
                lineToRelative(-0.1f, 0.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.92f, -0.33f)
                lineToRelative(-0.05f, -0.1f)
                lineToRelative(-1f, -2.52f)
                horizontalLineToRelative(-4.1f)
                lineToRelative(-1f, 2.52f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.88f, 0.45f)
                lineToRelative(-0.1f, -0.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.45f, -0.87f)
                lineToRelative(0.03f, -0.1f)
                lineToRelative(3.76f, -9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.34f, -0.1f)
                lineToRelative(0.05f, 0.1f)
                lineToRelative(3.01f, 7.64f)
                lineTo(15.04f, 3.5f)
                lineTo(10.21f, 17.1f)
                close()
                moveToRelative(-3.7f, -5.32f)
                lineTo(5.03f, 15.5f)
                horizontalLineToRelative(2.92f)
                lineTo(6.5f, 11.8f)
                close()
                moveTo(15.74f, 6f)
                lineToRelative(-2.67f, 7.51f)
                horizontalLineToRelative(5.33f)
                lineTo(15.75f, 6f)
                close()
            }
        }.build()
        return _TextFontSize24!!
    }

@Suppress("ObjectPropertyName")
private var _TextFontSize24: ImageVector? = null
