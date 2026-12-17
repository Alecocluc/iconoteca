package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DualScreenStatusBar24: ImageVector
    get() {
        if (_DualScreenStatusBar24 != null) {
            return _DualScreenStatusBar24!!
        }
        _DualScreenStatusBar24 = ImageVector.Builder(
            name = "DualScreenStatusBar24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.75f, 4f)
                horizontalLineToRelative(7.5f)
                curveTo(21.2f, 4f, 22f, 4.8f, 22f, 5.75f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 0.97f, -0.79f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(3.75f)
                curveTo(2.78f, 20f, 2f, 19.2f, 2f, 18.25f)
                verticalLineTo(5.75f)
                curveTo(2f, 4.8f, 2.78f, 4f, 3.75f, 4f)
                horizontalLineToRelative(9f)
                close()
                moveToRelative(7.5f, 1.5f)
                horizontalLineToRelative(-7.5f)
                verticalLineToRelative(13f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.13f, 0f, 0.25f, -0.11f, 0.25f, -0.25f)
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
                moveToRelative(7.5f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(4.5f)
                close()
            }
        }.build()
        return _DualScreenStatusBar24!!
    }

@Suppress("ObjectPropertyName")
private var _DualScreenStatusBar24: ImageVector? = null
