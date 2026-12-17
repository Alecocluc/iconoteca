package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DataBarVerticalArrowDown16: ImageVector
    get() {
        if (_DataBarVerticalArrowDown16 != null) {
            return _DataBarVerticalArrowDown16!!
        }
        _DataBarVerticalArrowDown16 = ImageVector.Builder(
            name = "DataBarVerticalArrowDown16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                verticalLineToRelative(4.1f)
                curveToRelative(0.32f, -0.16f, 0.65f, -0.3f, 1f, -0.4f)
                verticalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(3.52f)
                arcToRelative(5.57f, 5.57f, 0f, false, true, 1f, 0f)
                verticalLineTo(2.5f)
                close()
                moveToRelative(-4f, 3f)
                verticalLineToRelative(1.76f)
                curveToRelative(-0.38f, 0.31f, -0.72f, 0.67f, -1f, 1.08f)
                verticalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.5f, 0.07f, 1f, 0.2f, 1.47f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 11.5f)
                verticalLineToRelative(-6f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                close()
                moveTo(2.5f, 7f)
                curveTo(3.33f, 7f, 4f, 7.67f, 4f, 8.5f)
                verticalLineToRelative(3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineToRelative(-3f)
                curveTo(1f, 7.67f, 1.67f, 7f, 2.5f, 7f)
                close()
                moveTo(3f, 8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(13f, 3f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4.85f, 2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(12f, 12.29f)
                verticalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(2.8f)
                lineToRelative(-1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                close()
            }
        }.build()
        return _DataBarVerticalArrowDown16!!
    }

@Suppress("ObjectPropertyName")
private var _DataBarVerticalArrowDown16: ImageVector? = null
