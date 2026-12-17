package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TeardropBottomRight16: ImageVector
    get() {
        if (_TeardropBottomRight16 != null) {
            return _TeardropBottomRight16!!
        }
        _TeardropBottomRight16 = ImageVector.Builder(
            name = "TeardropBottomRight16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 8f)
                arcToRelative(7f, 7f, 0f, false, true, 14f, 0f)
                verticalLineToRelative(5.25f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(8f)
                arcToRelative(7f, 7f, 0f, false, true, -7f, -7f)
                close()
            }
        }.build()
        return _TeardropBottomRight16!!
    }

@Suppress("ObjectPropertyName")
private var _TeardropBottomRight16: ImageVector? = null
