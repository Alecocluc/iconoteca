package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ContractUpRight48: ImageVector
    get() {
        if (_ContractUpRight48 != null) {
            return _ContractUpRight48!!
        }
        _ContractUpRight48 = ImageVector.Builder(
            name = "ContractUpRight48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.25f, 6f)
                arcTo(6.25f, 6.25f, 0f, false, false, 6f, 12.25f)
                verticalLineToRelative(7.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineToRelative(-7.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, -3.75f)
                horizontalLineTo(24f)
                verticalLineToRelative(10.25f)
                curveToRelative(0f, 2.9f, 2.35f, 5.25f, 5.25f, 5.25f)
                horizontalLineTo(39.5f)
                verticalLineToRelative(11.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, 3.75f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(7.5f)
                curveTo(39.2f, 42f, 42f, 39.2f, 42f, 35.75f)
                verticalLineToRelative(-23.5f)
                curveTo(42f, 8.8f, 39.2f, 6f, 35.75f, 6f)
                horizontalLineToRelative(-23.5f)
                close()
                moveTo(26.5f, 18.75f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(9.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, 3.75f)
                verticalLineToRelative(9.25f)
                horizontalLineTo(29.25f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.75f, -2.75f)
                close()
                moveTo(6f, 28.25f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(9.48f)
                lineTo(6.37f, 39.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, 1.76f)
                lineTo(18.5f, 31.27f)
                verticalLineToRelative(9.48f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineToRelative(-12.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(7.25f)
                curveTo(6.56f, 27f, 6f, 27.56f, 6f, 28.25f)
                close()
            }
        }.build()
        return _ContractUpRight48!!
    }

@Suppress("ObjectPropertyName")
private var _ContractUpRight48: ImageVector? = null
