package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Phone16: ImageVector
    get() {
        if (_Phone16 != null) {
            return _Phone16!!
        }
        _Phone16 = ImageVector.Builder(
            name = "Phone16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 2.75f)
                curveTo(4f, 1.78f, 4.78f, 1f, 5.75f, 1f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-4.5f)
                curveTo(4.78f, 15f, 4f, 14.22f, 4f, 13.25f)
                verticalLineTo(2.75f)
                close()
                moveTo(7f, 12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _Phone16!!
    }

@Suppress("ObjectPropertyName")
private var _Phone16: ImageVector? = null
