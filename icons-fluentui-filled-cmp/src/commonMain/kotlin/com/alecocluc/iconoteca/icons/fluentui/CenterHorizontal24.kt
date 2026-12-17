package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CenterHorizontal24: ImageVector
    get() {
        if (_CenterHorizontal24 != null) {
            return _CenterHorizontal24!!
        }
        _CenterHorizontal24 = ImageVector.Builder(
            name = "CenterHorizontal24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.75f, 3f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(16.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(3.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(16.5f, 0f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(16.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(3.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(-10f, 2f)
                curveTo(9.01f, 5f, 8f, 6f, 8f, 7.25f)
                verticalLineToRelative(9.5f)
                curveTo(8f, 17.99f, 9f, 19f, 10.25f, 19f)
                horizontalLineToRelative(3.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-9.5f)
                curveTo(16f, 6.01f, 15f, 5f, 13.75f, 5f)
                horizontalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _CenterHorizontal24!!
    }

@Suppress("ObjectPropertyName")
private var _CenterHorizontal24: ImageVector? = null
