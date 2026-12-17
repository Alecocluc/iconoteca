package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CheckmarkNote20: ImageVector
    get() {
        if (_CheckmarkNote20 != null) {
            return _CheckmarkNote20!!
        }
        _CheckmarkNote20 = ImageVector.Builder(
            name = "CheckmarkNote20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.67f, 9.13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.04f)
                lineToRelative(3.65f, 4.1f)
                lineTo(16.15f, 3.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineToRelative(-10.5f, 10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.72f, -0.02f)
                lineToRelative(-4f, -4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.04f, -0.7f)
                close()
                moveTo(11f, 13f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(6.5f, 3f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                close()
                moveToRelative(-4f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                close()
            }
        }.build()
        return _CheckmarkNote20!!
    }

@Suppress("ObjectPropertyName")
private var _CheckmarkNote20: ImageVector? = null
