package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DualScreenMirror24: ImageVector
    get() {
        if (_DualScreenMirror24 != null) {
            return _DualScreenMirror24!!
        }
        _DualScreenMirror24 = ImageVector.Builder(
            name = "DualScreenMirror24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.17f, 9.42f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.34f, 0f)
                lineToRelative(-2.25f, 4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.67f, 1.08f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.67f, -1.08f)
                lineToRelative(-2.25f, -4.5f)
                close()
                moveToRelative(-1.7f, 4.08f)
                lineToRelative(1.03f, -2.07f)
                lineToRelative(1.04f, 2.07f)
                horizontalLineToRelative(-2.08f)
                close()
                moveTo(7.5f, 9f)
                curveToRelative(0.28f, 0f, 0.54f, 0.16f, 0.67f, 0.42f)
                lineToRelative(2.25f, 4.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 9.75f, 15f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.67f, -1.08f)
                lineToRelative(2.25f, -4.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 7.5f, 9f)
                close()
                moveToRelative(0f, 2.43f)
                lineTo(6.46f, 13.5f)
                horizontalLineToRelative(2.08f)
                lineTo(7.5f, 11.43f)
                close()
                moveTo(12.76f, 4f)
                horizontalLineToRelative(7.5f)
                curveTo(21.21f, 4f, 22f, 4.8f, 22f, 5.75f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(3.75f)
                curveToRelative(-0.96f, 0f, -1.74f, -0.79f, -1.74f, -1.75f)
                verticalLineTo(5.75f)
                curveTo(2f, 4.8f, 2.79f, 4f, 3.76f, 4f)
                horizontalLineToRelative(9f)
                close()
                moveToRelative(7.5f, 1.5f)
                horizontalLineToRelative(-7.5f)
                verticalLineToRelative(13f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.13f, 0f, 0.24f, -0.11f, 0.24f, -0.25f)
                verticalLineTo(5.75f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, -0.25f)
                close()
                moveToRelative(-9f, 0f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 0.14f, 0.11f, 0.25f, 0.25f, 0.25f)
                horizontalLineToRelative(7.5f)
                verticalLineToRelative(-13f)
                close()
            }
        }.build()
        return _DualScreenMirror24!!
    }

@Suppress("ObjectPropertyName")
private var _DualScreenMirror24: ImageVector? = null
