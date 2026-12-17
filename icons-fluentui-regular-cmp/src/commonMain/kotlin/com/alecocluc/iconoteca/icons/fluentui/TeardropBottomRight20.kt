package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TeardropBottomRight20: ImageVector
    get() {
        if (_TeardropBottomRight20 != null) {
            return _TeardropBottomRight20!!
        }
        _TeardropBottomRight20 = ImageVector.Builder(
            name = "TeardropBottomRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 10f)
                arcToRelative(8f, 8f, 0f, true, true, 16f, 0f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-6f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                close()
                moveToRelative(8f, -7f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, 14f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-6f)
                arcToRelative(7f, 7f, 0f, false, false, -7f, -7f)
                close()
            }
        }.build()
        return _TeardropBottomRight20!!
    }

@Suppress("ObjectPropertyName")
private var _TeardropBottomRight20: ImageVector? = null
