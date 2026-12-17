package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Ruler28: ImageVector
    get() {
        if (_Ruler28 != null) {
            return _Ruler28!!
        }
        _Ruler28 = ImageVector.Builder(
            name = "Ruler28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.75f, 2f)
                arcTo(2.75f, 2.75f, 0f, false, false, 8f, 4.75f)
                verticalLineToRelative(18.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 10.75f, 26f)
                horizontalLineToRelative(6.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 20f, 23.25f)
                verticalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 17.25f, 2f)
                horizontalLineToRelative(-6.5f)
                close()
                moveTo(9.5f, 14.75f)
                horizontalLineToRelative(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(9.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(9.5f)
                verticalLineTo(7.25f)
                horizontalLineToRelative(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(6.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(18.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-6.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(9.5f)
                verticalLineTo(18.5f)
                horizontalLineToRelative(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(-2.25f)
                close()
            }
        }.build()
        return _Ruler28!!
    }

@Suppress("ObjectPropertyName")
private var _Ruler28: ImageVector? = null
