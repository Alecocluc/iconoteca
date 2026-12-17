package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DualScreenClock24: ImageVector
    get() {
        if (_DualScreenClock24 != null) {
            return _DualScreenClock24!!
        }
        _DualScreenClock24 = ImageVector.Builder(
            name = "DualScreenClock24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 9.97f)
                verticalLineToRelative(10.28f)
                curveToRelative(0f, 0.97f, -0.79f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(13f)
                curveToRelative(-0.09f, 0f, -0.17f, 0f, -0.26f, -0.02f)
                verticalLineTo(11.8f)
                arcTo(6.47f, 6.47f, 0f, false, false, 22f, 9.97f)
                close()
                moveTo(10.02f, 6f)
                arcToRelative(6.63f, 6.63f, 0f, false, false, 1.22f, 4.32f)
                verticalLineToRelative(11.66f)
                lineTo(11f, 22f)
                horizontalLineTo(3.75f)
                curveTo(2.78f, 22f, 2f, 21.2f, 2f, 20.25f)
                verticalLineTo(7.75f)
                curveTo(2f, 6.78f, 2.78f, 6f, 3.75f, 6f)
                horizontalLineToRelative(6.27f)
                close()
                moveToRelative(-0.78f, 11.5f)
                horizontalLineToRelative(-1.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(9.34f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-0.1f)
                close()
                moveToRelative(7f, 0f)
                horizontalLineToRelative(-1.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(16.34f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-0.1f)
                close()
                moveTo(16.5f, 1f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveToRelative(-1f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(16f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _DualScreenClock24!!
    }

@Suppress("ObjectPropertyName")
private var _DualScreenClock24: ImageVector? = null
