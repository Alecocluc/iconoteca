package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Presenter48: ImageVector
    get() {
        if (_Presenter48 != null) {
            return _Presenter48!!
        }
        _Presenter48 = ImageVector.Builder(
            name = "Presenter48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40.75f, 23f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0.88f, 2.13f)
                lineTo(31f, 35.77f)
                verticalLineToRelative(3.98f)
                curveTo(31f, 42.1f, 29.1f, 44f, 26.75f, 44f)
                horizontalLineToRelative(-5.5f)
                arcTo(4.25f, 4.25f, 0f, false, true, 17f, 39.75f)
                verticalLineToRelative(-3.98f)
                lineTo(6.37f, 25.13f)
                arcTo(1.25f, 1.25f, 0f, false, true, 7.25f, 23f)
                horizontalLineToRelative(33.5f)
                close()
                moveToRelative(-13.5f, -7f)
                curveToRelative(2.35f, 0f, 4.25f, 1.9f, 4.25f, 4.25f)
                verticalLineTo(21f)
                horizontalLineToRelative(-15f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -2.35f, 1.9f, -4.25f, 4.25f, -4.25f)
                horizontalLineToRelative(6.5f)
                close()
                moveTo(24f, 4f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
            }
        }.build()
        return _Presenter48!!
    }

@Suppress("ObjectPropertyName")
private var _Presenter48: ImageVector? = null
