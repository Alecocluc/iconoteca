package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Home28: ImageVector
    get() {
        if (_Home28 != null) {
            return _Home28!!
        }
        _Home28 = ImageVector.Builder(
            name = "Home28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.4f, 3.5f)
                curveToRelative(-0.81f, -0.66f, -1.99f, -0.66f, -2.8f, 0f)
                lineTo(4.83f, 9.7f)
                arcTo(2.25f, 2.25f, 0f, false, false, 4f, 11.47f)
                verticalLineToRelative(11.28f)
                curveTo(4f, 23.99f, 5f, 25f, 6.25f, 25f)
                horizontalLineToRelative(2.5f)
                curveTo(9.99f, 25f, 11f, 24f, 11f, 22.75f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(2.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(11.47f)
                curveToRelative(0f, -0.68f, -0.31f, -1.33f, -0.84f, -1.76f)
                lineTo(15.4f, 3.5f)
                close()
            }
        }.build()
        return _Home28!!
    }

@Suppress("ObjectPropertyName")
private var _Home28: ImageVector? = null
