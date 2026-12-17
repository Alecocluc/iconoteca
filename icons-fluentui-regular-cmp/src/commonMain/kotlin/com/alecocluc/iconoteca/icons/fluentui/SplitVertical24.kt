package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SplitVertical24: ImageVector
    get() {
        if (_SplitVertical24 != null) {
            return _SplitVertical24!!
        }
        _SplitVertical24 = ImageVector.Builder(
            name = "SplitVertical24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(2.75f)
                close()
                moveTo(4.25f, 4f)
                curveTo(3.01f, 4f, 2f, 5f, 2f, 6.25f)
                verticalLineToRelative(11.5f)
                curveTo(2f, 18.99f, 3f, 20f, 4.25f, 20f)
                horizontalLineTo(10f)
                verticalLineToRelative(-1.5f)
                horizontalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineTo(10f)
                verticalLineTo(4f)
                horizontalLineTo(4.25f)
                close()
                moveToRelative(15f, 14.5f)
                horizontalLineTo(13.5f)
                verticalLineTo(20f)
                horizontalLineToRelative(5.75f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(13.5f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(5.75f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                close()
            }
        }.build()
        return _SplitVertical24!!
    }

@Suppress("ObjectPropertyName")
private var _SplitVertical24: ImageVector? = null
