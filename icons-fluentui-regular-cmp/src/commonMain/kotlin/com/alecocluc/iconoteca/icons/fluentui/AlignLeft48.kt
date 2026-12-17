package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AlignLeft48: ImageVector
    get() {
        if (_AlignLeft48 != null) {
            return _AlignLeft48!!
        }
        _AlignLeft48 = ImageVector.Builder(
            name = "AlignLeft48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 5.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                verticalLineToRelative(37.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineTo(5.25f)
                close()
                moveTo(15.75f, 26f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -4.25f, 4.25f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 2.35f, 1.9f, 4.25f, 4.25f, 4.25f)
                horizontalLineToRelative(15f)
                curveTo(33.1f, 40f, 35f, 38.1f, 35f, 35.75f)
                verticalLineToRelative(-5.5f)
                curveTo(35f, 27.9f, 33.1f, 26f, 30.75f, 26f)
                horizontalLineToRelative(-15f)
                close()
                moveTo(14f, 30.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(15f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-15f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-5.5f)
                close()
                moveToRelative(-2.5f, -18f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 2.35f, 1.9f, 4.25f, 4.25f, 4.25f)
                horizontalLineTo(38f)
                curveToRelative(2.35f, 0f, 4.25f, -1.9f, 4.25f, -4.25f)
                verticalLineToRelative(-5.5f)
                curveTo(42.25f, 9.9f, 40.35f, 8f, 38f, 8f)
                horizontalLineTo(15.75f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -4.25f, 4.25f)
                close()
                moveToRelative(2.5f, 5.5f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineTo(38f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(15.75f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                close()
            }
        }.build()
        return _AlignLeft48!!
    }

@Suppress("ObjectPropertyName")
private var _AlignLeft48: ImageVector? = null
