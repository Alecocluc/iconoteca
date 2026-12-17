package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DualScreenSpan24: ImageVector
    get() {
        if (_DualScreenSpan24 != null) {
            return _DualScreenSpan24!!
        }
        _DualScreenSpan24 = ImageVector.Builder(
            name = "DualScreenSpan24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 5.75f)
                curveTo(22f, 4.8f, 21.22f, 4f, 20.25f, 4f)
                horizontalLineToRelative(-7.24f)
                lineToRelative(-0.26f, 0.02f)
                verticalLineToRelative(7.23f)
                horizontalLineToRelative(4.83f)
                lineToRelative(-0.89f, -1f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.12f, -1f)
                lineToRelative(2f, 2.25f)
                curveToRelative(0.25f, 0.29f, 0.25f, 0.71f, 0f, 1f)
                lineToRelative(-2f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.12f, -1f)
                lineToRelative(0.9f, -1f)
                horizontalLineToRelative(-4.84f)
                verticalLineToRelative(7.23f)
                lineToRelative(0.26f, 0.02f)
                horizontalLineToRelative(7.24f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(5.75f)
                close()
                moveToRelative(-10.75f, 5.5f)
                horizontalLineTo(6.42f)
                lineToRelative(0.9f, -1f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.13f, -1f)
                lineToRelative(-2f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1f)
                lineToRelative(2f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.12f, -1f)
                lineToRelative(-0.89f, -1f)
                horizontalLineToRelative(4.83f)
                verticalLineToRelative(7.23f)
                lineToRelative(-0.24f, 0.02f)
                horizontalLineTo(3.76f)
                curveTo(2.79f, 20f, 2f, 19.2f, 2f, 18.25f)
                verticalLineTo(5.75f)
                curveTo(2f, 4.8f, 2.79f, 4f, 3.76f, 4f)
                horizontalLineTo(11f)
                curveToRelative(0.08f, 0f, 0.16f, 0f, 0.24f, 0.02f)
                verticalLineToRelative(7.23f)
                close()
            }
        }.build()
        return _DualScreenSpan24!!
    }

@Suppress("ObjectPropertyName")
private var _DualScreenSpan24: ImageVector? = null
