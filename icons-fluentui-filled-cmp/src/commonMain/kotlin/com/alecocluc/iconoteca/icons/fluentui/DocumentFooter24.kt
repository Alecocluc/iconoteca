package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentFooter24: ImageVector
    get() {
        if (_DocumentFooter24 != null) {
            return _DocumentFooter24!!
        }
        _DocumentFooter24 = ImageVector.Builder(
            name = "DocumentFooter24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.75f, 2f)
                curveToRelative(1.19f, 0f, 2.16f, 0.92f, 2.24f, 2.1f)
                verticalLineToRelative(15.65f)
                curveToRelative(0f, 1.18f, -0.92f, 2.16f, -2.09f, 2.24f)
                horizontalLineTo(6.25f)
                curveToRelative(-1.2f, 0f, -2.17f, -0.92f, -2.25f, -2.1f)
                verticalLineTo(4.25f)
                curveTo(4f, 3.07f, 4.92f, 2.09f, 6.1f, 2f)
                horizontalLineToRelative(11.65f)
                close()
                moveTo(8.5f, 16f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                horizontalLineToRelative(7f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineToRelative(-7f)
                close()
            }
        }.build()
        return _DocumentFooter24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentFooter24: ImageVector? = null
