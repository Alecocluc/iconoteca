package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DataBarHorizontal24: ImageVector
    get() {
        if (_DataBarHorizontal24 != null) {
            return _DataBarHorizontal24!!
        }
        _DataBarHorizontal24 = ImageVector.Builder(
            name = "DataBarHorizontal24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 18.25f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(5.25f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 0f, 4.5f)
                horizontalLineToRelative(13.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                close()
                moveToRelative(-4f, -6.5f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-9.5f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 0f, 4.5f)
                horizontalLineToRelative(9.5f)
                curveTo(16f, 14f, 17f, 13f, 17f, 11.75f)
                close()
                moveToRelative(-4f, -6.5f)
                curveTo(13f, 4.01f, 12f, 3f, 10.75f, 3f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, 4.5f)
                horizontalLineToRelative(5.5f)
                curveTo(12f, 7.5f, 13f, 6.5f, 13f, 5.25f)
                close()
                moveToRelative(6.5f, 13f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(13.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                close()
                moveToRelative(-4f, -6.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(9.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                close()
                moveToRelative(-4f, -6.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                close()
            }
        }.build()
        return _DataBarHorizontal24!!
    }

@Suppress("ObjectPropertyName")
private var _DataBarHorizontal24: ImageVector? = null
