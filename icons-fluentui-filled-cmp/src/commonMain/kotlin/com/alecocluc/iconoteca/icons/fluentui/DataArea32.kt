package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DataArea32: ImageVector
    get() {
        if (_DataArea32 != null) {
            return _DataArea32!!
        }
        _DataArea32 = ImageVector.Builder(
            name = "DataArea32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 4.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(20.5f)
                curveTo(3f, 27.1f, 4.9f, 29f, 7.25f, 29f)
                horizontalLineToRelative(20.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(7.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(4.25f)
                close()
                moveTo(7.25f, 25f)
                horizontalLineTo(26f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, -1.6f, -0.8f)
                lineToRelative(-7.5f, 5.63f)
                lineToRelative(-5.45f, -2.72f)
                arcToRelative(1f, 1f, 0f, false, false, -0.84f, -0.03f)
                lineTo(7f, 12.63f)
                verticalLineToRelative(12.12f)
                curveToRelative(0f, 0.14f, 0.11f, 0.25f, 0.25f, 0.25f)
                close()
            }
        }.build()
        return _DataArea32!!
    }

@Suppress("ObjectPropertyName")
private var _DataArea32: ImageVector? = null
