package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DualScreenSpan24: ImageVector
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
                moveTo(8.31f, 10.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.12f, -1f)
                lineToRelative(-2f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1f)
                lineToRelative(2f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.12f, -1f)
                lineToRelative(-0.89f, -1f)
                horizontalLineToRelative(9.16f)
                lineToRelative(-0.89f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.12f, 1f)
                lineToRelative(2f, -2.25f)
                lineToRelative(0.01f, -0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.01f, -0.99f)
                lineToRelative(-2f, -2.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.12f, 1f)
                lineToRelative(0.9f, 1f)
                horizontalLineTo(7.41f)
                lineToRelative(0.9f, -1f)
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
                verticalLineToRelative(5f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 0.14f, 0.11f, 0.25f, 0.25f, 0.25f)
                horizontalLineToRelative(7.5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.13f, 0f, 0.24f, -0.11f, 0.24f, -0.25f)
                verticalLineTo(5.75f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, -0.25f)
                close()
            }
        }.build()
        return _DualScreenSpan24!!
    }

@Suppress("ObjectPropertyName")
private var _DualScreenSpan24: ImageVector? = null
