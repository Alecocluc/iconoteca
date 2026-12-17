package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Luggage24: ImageVector
    get() {
        if (_Luggage24 != null) {
            return _Luggage24!!
        }
        _Luggage24 = ImageVector.Builder(
            name = "Luggage24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.75f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(9f)
                verticalLineTo(5f)
                horizontalLineToRelative(-0.75f)
                arcTo(3.25f, 3.25f, 0f, false, false, 5f, 8.25f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 1.35f, 0.83f, 2.51f, 2f, 3f)
                verticalLineToRelative(1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-0.75f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-1f)
                curveToRelative(1.17f, -0.49f, 2f, -1.65f, 2f, -3f)
                verticalLineToRelative(-9f)
                curveTo(19f, 6.45f, 17.54f, 5f, 15.75f, 5f)
                horizontalLineTo(15f)
                verticalLineTo(3.5f)
                horizontalLineToRelative(0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-6.5f)
                close()
                moveToRelative(4.75f, 1.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(-3f)
                verticalLineTo(3.5f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(-5.25f, 3f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-7.5f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                close()
                moveTo(8f, 9.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-6.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 8f, 9.75f)
                close()
            }
        }.build()
        return _Luggage24!!
    }

@Suppress("ObjectPropertyName")
private var _Luggage24: ImageVector? = null
