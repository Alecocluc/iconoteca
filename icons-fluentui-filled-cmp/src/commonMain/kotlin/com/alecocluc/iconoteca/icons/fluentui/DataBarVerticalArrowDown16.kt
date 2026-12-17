package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DataBarVerticalArrowDown16: ImageVector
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
                moveTo(10.5f, 1f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(3.52f)
                arcToRelative(5.57f, 5.57f, 0f, false, false, -3f, 0.58f)
                verticalLineTo(2.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                close()
                moveTo(6f, 11.5f)
                curveToRelative(0f, -1.7f, 0.78f, -3.23f, 2f, -4.24f)
                verticalLineTo(5.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.73f, 0.51f, 1.33f, 1.2f, 1.47f)
                arcTo(5.5f, 5.5f, 0f, false, true, 6f, 11.5f)
                close()
                moveTo(2.5f, 7f)
                curveTo(3.33f, 7f, 4f, 7.67f, 4f, 8.5f)
                verticalLineToRelative(3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineToRelative(-3f)
                curveTo(1f, 7.67f, 1.67f, 7f, 2.5f, 7f)
                close()
                moveTo(16f, 11.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4.85f, 2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, 0.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, -0.15f)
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
