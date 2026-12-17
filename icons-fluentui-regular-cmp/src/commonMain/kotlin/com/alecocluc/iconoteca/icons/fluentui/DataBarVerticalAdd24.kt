package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DataBarVerticalAdd24: ImageVector
    get() {
        if (_DataBarVerticalAdd24 != null) {
            return _DataBarVerticalAdd24!!
        }
        _DataBarVerticalAdd24 = ImageVector.Builder(
            name = "DataBarVerticalAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.25f, 3f)
                curveTo(17f, 3f, 16f, 4f, 16f, 5.25f)
                verticalLineToRelative(5.92f)
                curveToRelative(0.48f, -0.11f, 0.98f, -0.17f, 1.5f, -0.17f)
                verticalLineTo(5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(5.92f)
                curveToRelative(0.53f, 0.13f, 1.03f, 0.32f, 1.5f, 0.56f)
                verticalLineTo(5.25f)
                curveTo(20.5f, 4f, 19.5f, 3f, 18.25f, 3f)
                close()
                moveTo(14f, 9.25f)
                verticalLineToRelative(2.77f)
                curveToRelative(-0.57f, 0.36f, -1.07f, 0.81f, -1.5f, 1.33f)
                verticalLineToRelative(-4.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(8.1f)
                arcToRelative(6.75f, 6.75f, 0f, false, false, 0f, 0.3f)
                verticalLineToRelative(1.1f)
                curveToRelative(0f, 0.23f, 0.1f, 0.43f, 0.25f, 0.56f)
                curveToRelative(0.18f, 0.6f, 0.43f, 1.16f, 0.76f, 1.68f)
                lineToRelative(-0.26f, 0.01f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineToRelative(-9.5f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, 4.5f, 0f)
                close()
                moveToRelative(-11f, 4f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, 4.5f, 0f)
                verticalLineToRelative(5.5f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, -4.5f, 0f)
                verticalLineToRelative(-5.5f)
                close()
                moveToRelative(3f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-5.5f)
                close()
                moveToRelative(17f, 4.25f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveToRelative(-5f, 0.5f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(18f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(17f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                verticalLineTo(17f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(18f)
                close()
            }
        }.build()
        return _DataBarVerticalAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _DataBarVerticalAdd24: ImageVector? = null
