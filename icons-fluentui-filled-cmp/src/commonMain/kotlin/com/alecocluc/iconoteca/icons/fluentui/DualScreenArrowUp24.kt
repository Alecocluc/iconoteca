package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DualScreenArrowUp24: ImageVector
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
                moveToRelative(6f, 15.55f)
                verticalLineTo(9.97f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -9.26f, 1.83f)
                verticalLineToRelative(10.18f)
                lineTo(13f, 22f)
                horizontalLineToRelative(7.25f)
                curveToRelative(0.96f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                close()
                moveToRelative(-7.26f, -2.75f)
                horizontalLineToRelative(1.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(14.64f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(0.1f)
                close()
                moveTo(10f, 6.5f)
                curveToRelative(0f, -0.17f, 0f, -0.33f, 0.02f, -0.5f)
                horizontalLineTo(3.75f)
                curveTo(2.78f, 6f, 2f, 6.78f, 2f, 7.75f)
                verticalLineToRelative(12.5f)
                curveTo(2f, 21.2f, 2.78f, 22f, 3.75f, 22f)
                horizontalLineTo(11f)
                curveToRelative(0.08f, 0f, 0.16f, 0f, 0.24f, -0.02f)
                verticalLineTo(10.32f)
                arcTo(6.47f, 6.47f, 0f, false, true, 10f, 6.5f)
                close()
                moveToRelative(-2.26f, 11f)
                horizontalLineToRelative(1.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(7.64f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(0.1f)
                close()
            }
        }.build()
        return _DualScreenArrowUp24!!
    }

@Suppress("ObjectPropertyName")
private var _DualScreenArrowUp24: ImageVector? = null
