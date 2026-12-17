package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.DataBarVerticalAscending16: ImageVector
    get() {
        if (_DataBarVerticalAscending16 != null) {
            return _DataBarVerticalAscending16!!
        }
        _DataBarVerticalAscending16 = ImageVector.Builder(
            name = "DataBarVerticalAscending16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF16BBDA), 1f to Color(0xFF0067BF), start = Offset(13.61f, -1.69f), end = Offset(21.66f, 2.07f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 3.68f)
                curveTo(14f, 2.75f, 13.33f, 2f, 12.5f, 2f)
                reflectiveCurveTo(11f, 2.75f, 11f, 3.68f)
                verticalLineToRelative(8.64f)
                curveToRelative(0f, 0.93f, 0.67f, 1.68f, 1.5f, 1.68f)
                reflectiveCurveToRelative(1.5f, -0.75f, 1.5f, -1.68f)
                verticalLineTo(3.68f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF16BBDA), 1f to Color(0xFF0067BF), start = Offset(7.29f, 2.8f), end = Offset(14.44f, 7.17f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 6.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                verticalLineToRelative(6f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                verticalLineToRelative(-6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF16BBDA), 1f to Color(0xFF0067BF), start = Offset(2.81f, 4.62f), end = Offset(8.14f, 9.51f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 9.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                verticalLineToRelative(-3f)
                close()
            }
        }.build()
        return _DataBarVerticalAscending16!!
    }

@Suppress("ObjectPropertyName")
private var _DataBarVerticalAscending16: ImageVector? = null
