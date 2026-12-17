package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DataBarVerticalEdit24: ImageVector
    get() {
        if (_DataBarVerticalEdit24 != null) {
            return _DataBarVerticalEdit24!!
        }
        _DataBarVerticalEdit24 = ImageVector.Builder(
            name = "DataBarVerticalEdit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.1f, 12.67f)
                arcToRelative(2.29f, 2.29f, 0f, false, true, 3.23f, 3.23f)
                lineToRelative(-5.9f, 5.9f)
                curveToRelative(-0.34f, 0.35f, -0.78f, 0.6f, -1.25f, 0.71f)
                lineToRelative(-1.83f, 0.46f)
                curveToRelative(-0.8f, 0.2f, -1.52f, -0.52f, -1.32f, -1.32f)
                lineToRelative(0.46f, -1.83f)
                curveToRelative(0.12f, -0.47f, 0.36f, -0.9f, 0.7f, -1.25f)
                lineToRelative(5.91f, -5.9f)
                close()
                moveTo(5.25f, 11f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(5.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -4.5f, 0f)
                verticalLineToRelative(-5.5f)
                curveTo(3f, 12f, 4f, 11f, 5.25f, 11f)
                close()
                moveToRelative(6.5f, -4f)
                curveTo(12.99f, 7f, 14f, 8f, 14f, 9.25f)
                verticalLineToRelative(7.1f)
                lineToRelative(-1.5f, 1.52f)
                curveToRelative(-0.48f, 0.47f, -0.82f, 1.06f, -0.98f, 1.7f)
                lineToRelative(-0.34f, 1.35f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -1.68f, -2.17f)
                verticalLineToRelative(-9.5f)
                curveTo(9.5f, 8f, 10.5f, 7f, 11.75f, 7f)
                close()
                moveToRelative(6.5f, -4f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineTo(11f)
                curveToRelative(-0.77f, 0.05f, -1.52f, 0.37f, -2.1f, 0.95f)
                lineToRelative(-2.4f, 2.4f)
                verticalLineTo(5.25f)
                curveTo(16f, 4f, 17f, 3f, 18.25f, 3f)
                close()
            }
        }.build()
        return _DataBarVerticalEdit24!!
    }

@Suppress("ObjectPropertyName")
private var _DataBarVerticalEdit24: ImageVector? = null
