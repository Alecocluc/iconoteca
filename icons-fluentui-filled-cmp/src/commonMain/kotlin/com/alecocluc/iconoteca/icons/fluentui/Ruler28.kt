package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Ruler28: ImageVector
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
                moveTo(9f, 2.63f)
                curveToRelative(0.48f, -0.4f, 1.09f, -0.63f, 1.75f, -0.63f)
                horizontalLineToRelative(6.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 20f, 4.75f)
                verticalLineToRelative(18.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 17.25f, 26f)
                horizontalLineToRelative(-6.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 8f, 23.25f)
                verticalLineTo(4.75f)
                arcToRelative(2.74f, 2.74f, 0f, false, true, 1f, -2.12f)
                close()
                moveToRelative(0.5f, 3.12f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(9.5f)
                close()
                moveToRelative(0f, 3.75f)
                verticalLineTo(11f)
                horizontalLineToRelative(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(9.5f)
                close()
                moveToRelative(0f, 3.75f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(9.5f)
                close()
                moveToRelative(0f, 3.75f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(9.5f)
                close()
                moveToRelative(0f, 3.75f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(9.5f)
                close()
            }
        }.build()
        return _Ruler28!!
    }

@Suppress("ObjectPropertyName")
private var _Ruler28: ImageVector? = null
