package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Desk28: ImageVector
    get() {
        if (_Desk28 != null) {
            return _Desk28!!
        }
        _Desk28 = ImageVector.Builder(
            name = "Desk28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.25f, 4f)
                arcTo(2.75f, 2.75f, 0f, false, true, 26f, 6.75f)
                verticalLineToRelative(16.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(10.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(10.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 11.25f, 24f)
                horizontalLineToRelative(-6.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 21.25f)
                verticalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.75f, 4f)
                horizontalLineToRelative(18.5f)
                close()
                moveTo(3.5f, 21.25f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(6.5f)
                curveToRelative(0.7f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(10.5f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(10.75f)
                close()
                moveTo(9.75f, 13f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3.5f)
                close()
                moveToRelative(-5f, -7.5f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineTo(9f)
                horizontalLineToRelative(21f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(4.75f)
                close()
            }
        }.build()
        return _Desk28!!
    }

@Suppress("ObjectPropertyName")
private var _Desk28: ImageVector? = null
