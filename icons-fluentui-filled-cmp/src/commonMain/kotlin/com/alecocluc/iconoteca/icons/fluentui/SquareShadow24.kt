package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SquareShadow24: ImageVector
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
                moveTo(13.75f, 2f)
                curveTo(15.55f, 2f, 17f, 3.46f, 17f, 5.25f)
                verticalLineTo(7f)
                horizontalLineToRelative(1.75f)
                curveTo(20.55f, 7f, 22f, 8.46f, 22f, 10.25f)
                verticalLineToRelative(8f)
                arcTo(3.75f, 3.75f, 0f, false, true, 18.25f, 22f)
                horizontalLineToRelative(-8f)
                arcTo(3.25f, 3.25f, 0f, false, true, 7f, 18.75f)
                verticalLineTo(17f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 13.75f)
                verticalLineToRelative(-8.5f)
                curveTo(2f, 3.45f, 3.46f, 2f, 5.25f, 2f)
                horizontalLineToRelative(8.5f)
                close()
                moveToRelative(-8.5f, 2f)
                curveTo(4.56f, 4f, 4f, 4.56f, 4f, 5.25f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(8.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-8.5f)
                curveTo(15f, 4.56f, 14.44f, 4f, 13.75f, 4f)
                horizontalLineToRelative(-8.5f)
                close()
            }
        }.build()
        return _SquareShadow24!!
    }

@Suppress("ObjectPropertyName")
private var _SquareShadow24: ImageVector? = null
