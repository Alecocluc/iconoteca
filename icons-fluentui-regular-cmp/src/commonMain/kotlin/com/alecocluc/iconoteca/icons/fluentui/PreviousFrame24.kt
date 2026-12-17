package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PreviousFrame24: ImageVector
    get() {
        if (_PreviousFrame24 != null) {
            return _PreviousFrame24!!
        }
        _PreviousFrame24 = ImageVector.Builder(
            name = "PreviousFrame24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.5f, 3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(16.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(3.75f)
                close()
                moveToRelative(-6.24f, -0.44f)
                curveToRelative(1.16f, -0.8f, 2.74f, 0.04f, 2.74f, 1.44f)
                verticalLineToRelative(14.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -2.75f, 1.43f)
                lineToRelative(-10.5f, -7.3f)
                curveToRelative(-1f, -0.7f, -1f, -2.19f, 0.01f, -2.88f)
                lineToRelative(10.5f, -7.2f)
                close()
                moveToRelative(1.24f, 1.44f)
                curveToRelative(0f, -0.2f, -0.22f, -0.32f, -0.4f, -0.2f)
                lineTo(2.62f, 11.74f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, 0f, 0.41f)
                lineToRelative(10.5f, 7.3f)
                curveToRelative(0.16f, 0.12f, 0.39f, 0f, 0.39f, -0.2f)
                verticalLineTo(4.75f)
                close()
            }
        }.build()
        return _PreviousFrame24!!
    }

@Suppress("ObjectPropertyName")
private var _PreviousFrame24: ImageVector? = null
