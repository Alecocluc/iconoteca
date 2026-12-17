package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowExit32: ImageVector
    get() {
        if (_ArrowExit32 != null) {
            return _ArrowExit32!!
        }
        _ArrowExit32 = ImageVector.Builder(
            name = "ArrowExit32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.25f, 2.5f)
                arcTo(4.75f, 4.75f, 0f, false, false, 2.5f, 7.25f)
                verticalLineToRelative(17.5f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 4.75f, 4.75f)
                horizontalLineToRelative(11.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(7.25f)
                curveTo(6.01f, 27f, 5f, 26f, 5f, 24.75f)
                verticalLineTo(7.25f)
                curveTo(5f, 6.01f, 6f, 5f, 7.25f, 5f)
                horizontalLineToRelative(11.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(7.25f)
                close()
                moveToRelative(15.88f, 6.12f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 1.76f)
                lineToRelative(4.36f, 4.37f)
                horizontalLineTo(11.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(14.48f)
                lineToRelative(-4.36f, 4.37f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, 1.76f)
                lineToRelative(6.5f, -6.5f)
                curveToRelative(0.5f, -0.48f, 0.5f, -1.28f, 0f, -1.76f)
                lineToRelative(-6.5f, -6.5f)
                close()
            }
        }.build()
        return _ArrowExit32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowExit32: ImageVector? = null
