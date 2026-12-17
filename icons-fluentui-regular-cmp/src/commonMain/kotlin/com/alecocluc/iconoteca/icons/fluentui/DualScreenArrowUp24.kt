package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DualScreenArrowUp24: ImageVector
    get() {
        if (_DualScreenArrowUp24 != null) {
            return _DualScreenArrowUp24!!
        }
        _DualScreenArrowUp24 = ImageVector.Builder(
            name = "DualScreenArrowUp24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 6.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-6f, -1.8f)
                verticalLineToRelative(4.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(4.7f)
                lineToRelative(1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineTo(16f, 4.71f)
                close()
                moveToRelative(-6f, 1.8f)
                curveToRelative(0f, -0.17f, 0f, -0.33f, 0.02f, -0.5f)
                horizontalLineTo(3.75f)
                curveTo(2.78f, 6f, 2f, 6.78f, 2f, 7.75f)
                verticalLineToRelative(12.5f)
                curveTo(2f, 21.2f, 2.78f, 22f, 3.75f, 22f)
                horizontalLineToRelative(16.5f)
                curveToRelative(0.96f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(9.97f)
                curveToRelative(-0.4f, 0.64f, -0.91f, 1.2f, -1.5f, 1.66f)
                verticalLineToRelative(8.62f)
                curveToRelative(0f, 0.14f, -0.12f, 0.25f, -0.25f, 0.25f)
                horizontalLineToRelative(-7.5f)
                verticalLineToRelative(-8.7f)
                curveToRelative(-0.58f, -0.4f, -1.09f, -0.9f, -1.5f, -1.47f)
                verticalLineTo(20.5f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.25f, -0.25f)
                verticalLineTo(7.75f)
                curveToRelative(0f, -0.14f, 0.11f, -0.25f, 0.25f, -0.25f)
                horizontalLineToRelative(6.33f)
                arcToRelative(6.55f, 6.55f, 0f, false, true, -0.08f, -1f)
                close()
                moveToRelative(6.99f, 11.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-1.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(1.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.65f, -0.75f)
                close()
                moveToRelative(-7f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-1.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(1.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.65f, -0.75f)
                close()
            }
        }.build()
        return _DualScreenArrowUp24!!
    }

@Suppress("ObjectPropertyName")
private var _DualScreenArrowUp24: ImageVector? = null
