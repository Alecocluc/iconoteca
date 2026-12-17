package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Ruler48: ImageVector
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
                moveTo(18.25f, 4f)
                arcTo(4.25f, 4.25f, 0f, false, false, 14f, 8.25f)
                verticalLineToRelative(31.5f)
                curveTo(14f, 42.1f, 15.9f, 44f, 18.25f, 44f)
                horizontalLineToRelative(11.5f)
                curveTo(32.1f, 44f, 34f, 42.1f, 34f, 39.75f)
                verticalLineTo(8.25f)
                curveTo(34f, 5.9f, 32.1f, 4f, 29.75f, 4f)
                horizontalLineToRelative(-11.5f)
                close()
                moveToRelative(-1.75f, 8.75f)
                horizontalLineToRelative(4.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(16.5f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(31.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-11.5f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(4.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(16.5f)
                verticalLineTo(31.5f)
                horizontalLineToRelative(8.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(16.5f)
                verticalLineToRelative(-3.75f)
                horizontalLineToRelative(4.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(16.5f)
                verticalLineTo(19f)
                horizontalLineToRelative(8.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(16.5f)
                verticalLineToRelative(-3.75f)
                close()
            }
        }.build()
        return _Ruler48!!
    }

@Suppress("ObjectPropertyName")
private var _Ruler48: ImageVector? = null
