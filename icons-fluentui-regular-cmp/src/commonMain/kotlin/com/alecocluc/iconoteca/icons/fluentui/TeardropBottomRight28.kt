package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TeardropBottomRight28: ImageVector
    get() {
        if (_TeardropBottomRight28 != null) {
            return _TeardropBottomRight28!!
        }
        _TeardropBottomRight28 = ImageVector.Builder(
            name = "TeardropBottomRight28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 13.75f)
                curveTo(2f, 7.26f, 7.26f, 2f, 13.75f, 2f)
                horizontalLineToRelative(0.5f)
                curveTo(20.74f, 2f, 26f, 7.26f, 26f, 13.75f)
                verticalLineToRelative(9.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 23.25f, 26f)
                horizontalLineToRelative(-9.5f)
                arcTo(11.75f, 11.75f, 0f, false, true, 2f, 14.25f)
                verticalLineToRelative(-0.5f)
                close()
                moveTo(13.75f, 3.5f)
                arcTo(10.25f, 10.25f, 0f, false, false, 3.5f, 13.75f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 5.66f, 4.59f, 10.25f, 10.25f, 10.25f)
                horizontalLineToRelative(9.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-9.5f)
                curveToRelative(0f, -5.66f, -4.59f, -10.25f, -10.25f, -10.25f)
                horizontalLineToRelative(-0.5f)
                close()
            }
        }.build()
        return _TeardropBottomRight28!!
    }

@Suppress("ObjectPropertyName")
private var _TeardropBottomRight28: ImageVector? = null
