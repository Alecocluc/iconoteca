package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Desk48: ImageVector
    get() {
        if (_Desk48 != null) {
            return _Desk48!!
        }
        _Desk48 = ImageVector.Builder(
            name = "Desk48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(39.75f, 8f)
                curveTo(42.1f, 8f, 44f, 9.9f, 44f, 12.25f)
                verticalLineToRelative(26.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineTo(18.5f)
                horizontalLineTo(24f)
                verticalLineToRelative(17.25f)
                curveTo(24f, 38.1f, 22.1f, 40f, 19.75f, 40f)
                horizontalLineTo(8.25f)
                arcTo(4.25f, 4.25f, 0f, false, true, 4f, 35.75f)
                verticalLineToRelative(-23.5f)
                curveTo(4f, 9.9f, 5.9f, 8f, 8.25f, 8f)
                horizontalLineToRelative(31.5f)
                close()
                moveTo(6.5f, 35.75f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(18.5f)
                horizontalLineToRelative(-15f)
                verticalLineToRelative(17.25f)
                close()
                moveTo(16.75f, 23f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(5.5f)
                close()
                moveToRelative(-8.5f, -12.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(16f)
                horizontalLineToRelative(35f)
                verticalLineToRelative(-3.75f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(8.25f)
                close()
            }
        }.build()
        return _Desk48!!
    }

@Suppress("ObjectPropertyName")
private var _Desk48: ImageVector? = null
