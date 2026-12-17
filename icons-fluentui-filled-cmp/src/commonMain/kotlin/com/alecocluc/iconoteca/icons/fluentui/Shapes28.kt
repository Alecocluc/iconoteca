package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Shapes28: ImageVector
    get() {
        if (_Shapes28 != null) {
            return _Shapes28!!
        }
        _Shapes28 = ImageVector.Builder(
            name = "Shapes28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                horizontalLineToRelative(-3.25f)
                arcTo(4.75f, 4.75f, 0f, false, false, 10f, 14.75f)
                verticalLineTo(18f)
                arcToRelative(8f, 8f, 0f, true, true, 0f, -16f)
                close()
                moveToRelative(1f, 12.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 14.75f, 11f)
                horizontalLineToRelative(7.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 26f, 14.75f)
                verticalLineToRelative(7.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 22.25f, 26f)
                horizontalLineToRelative(-7.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 11f, 22.25f)
                verticalLineToRelative(-7.5f)
                close()
            }
        }.build()
        return _Shapes28!!
    }

@Suppress("ObjectPropertyName")
private var _Shapes28: ImageVector? = null
