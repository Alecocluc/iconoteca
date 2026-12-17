package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Temperature32: ImageVector
    get() {
        if (_Temperature32 != null) {
            return _Temperature32!!
        }
        _Temperature32 = ImageVector.Builder(
            name = "Temperature32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 5.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -3.25f, 3.25f)
                verticalLineToRelative(9.75f)
                lineToRelative(-0.31f, 0.36f)
                arcToRelative(4.75f, 4.75f, 0f, true, false, 7.13f, 0f)
                lineToRelative(-0.32f, -0.36f)
                verticalLineTo(8.75f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                close()
                moveToRelative(-5.75f, 3.25f)
                arcToRelative(5.75f, 5.75f, 0f, false, true, 11.5f, 0f)
                verticalLineToRelative(8.83f)
                arcToRelative(7.25f, 7.25f, 0f, true, true, -11.5f, 0f)
                verticalLineTo(8.75f)
                close()
                moveToRelative(4.5f, 3.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                verticalLineToRelative(7.02f)
                arcToRelative(3f, 3f, 0f, true, true, -2.5f, 0f)
                verticalLineToRelative(-7.02f)
                close()
            }
        }.build()
        return _Temperature32!!
    }

@Suppress("ObjectPropertyName")
private var _Temperature32: ImageVector? = null
