package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Door32: ImageVector
    get() {
        if (_Door32 != null) {
            return _Door32!!
        }
        _Door32 = ImageVector.Builder(
            name = "Door32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.75f, 2f)
                curveTo(25.55f, 2f, 27f, 3.46f, 27f, 5.25f)
                verticalLineToRelative(21.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(8.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 5f, 26.92f)
                verticalLineTo(5.25f)
                curveTo(5f, 3.45f, 6.46f, 2f, 8.25f, 2f)
                horizontalLineToRelative(15.5f)
                close()
                moveTo(10.5f, 13.75f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0f, 3.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, -3.5f)
                close()
            }
        }.build()
        return _Door32!!
    }

@Suppress("ObjectPropertyName")
private var _Door32: ImageVector? = null
