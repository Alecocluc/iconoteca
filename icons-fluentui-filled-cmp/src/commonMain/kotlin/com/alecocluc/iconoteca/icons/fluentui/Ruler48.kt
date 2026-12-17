package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Ruler48: ImageVector
    get() {
        if (_Ruler48 != null) {
            return _Ruler48!!
        }
        _Ruler48 = ImageVector.Builder(
            name = "Ruler48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.02f, 7.82f)
                arcTo(4.25f, 4.25f, 0f, false, true, 18.25f, 4f)
                horizontalLineToRelative(11.5f)
                curveTo(32.1f, 4f, 34f, 5.9f, 34f, 8.25f)
                verticalLineToRelative(31.5f)
                curveTo(34f, 42.1f, 32.1f, 44f, 29.75f, 44f)
                horizontalLineToRelative(-11.5f)
                arcTo(4.25f, 4.25f, 0f, false, true, 14f, 39.75f)
                verticalLineTo(8.25f)
                curveToRelative(0f, -0.15f, 0f, -0.3f, 0.02f, -0.43f)
                close()
                moveToRelative(2.48f, 2.43f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(4.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(16.5f)
                close()
                moveToRelative(0f, 6.25f)
                verticalLineTo(19f)
                horizontalLineToRelative(8.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(16.5f)
                close()
                moveToRelative(0f, 6.25f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(4.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(16.5f)
                close()
                moveToRelative(0f, 6.25f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(8.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(16.5f)
                close()
                moveToRelative(0f, 6.25f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(4.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(16.5f)
                close()
            }
        }.build()
        return _Ruler48!!
    }

@Suppress("ObjectPropertyName")
private var _Ruler48: ImageVector? = null
