package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SquareShadow24: ImageVector
    get() {
        if (_SquareShadow24 != null) {
            return _SquareShadow24!!
        }
        _SquareShadow24 = ImageVector.Builder(
            name = "SquareShadow24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.88f, 2f)
                curveTo(15.6f, 2f, 17f, 3.4f, 17f, 5.13f)
                verticalLineTo(7f)
                horizontalLineToRelative(1.88f)
                curveTo(20.6f, 7f, 22f, 8.4f, 22f, 10.13f)
                verticalLineToRelative(8.74f)
                curveTo(22f, 20.6f, 20.6f, 22f, 18.87f, 22f)
                horizontalLineToRelative(-8.75f)
                arcTo(3.12f, 3.12f, 0f, false, true, 7f, 18.87f)
                verticalLineTo(17f)
                horizontalLineTo(5.12f)
                arcTo(3.12f, 3.12f, 0f, false, true, 2f, 13.87f)
                verticalLineTo(5.13f)
                curveTo(2f, 3.4f, 3.4f, 2f, 5.13f, 2f)
                horizontalLineToRelative(8.75f)
                close()
                moveTo(5.24f, 3.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(8.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-8.5f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-8.5f)
                close()
            }
        }.build()
        return _SquareShadow24!!
    }

@Suppress("ObjectPropertyName")
private var _SquareShadow24: ImageVector? = null
