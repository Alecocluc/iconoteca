package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DataWaterfall20: ImageVector
    get() {
        if (_DataWaterfall20 != null) {
            return _DataWaterfall20!!
        }
        _DataWaterfall20 = ImageVector.Builder(
            name = "DataWaterfall20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(4.5f)
                horizontalLineToRelative(6f)
                curveToRelative(1.04f, 0f, 2f, 0.74f, 2f, 1.8f)
                verticalLineTo(16f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(13f)
                curveToRelative(-1.04f, 0f, -2f, -0.74f, -2f, -1.8f)
                verticalLineToRelative(-4.7f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(4f)
                horizontalLineTo(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(4f, 4f)
                verticalLineToRelative(4.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(3f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(4f)
                close()
                moveToRelative(12f, 12f)
                verticalLineToRelative(-4.7f)
                curveToRelative(0f, -0.38f, -0.38f, -0.8f, -1f, -0.8f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(4.7f)
                curveToRelative(0f, 0.38f, 0.38f, 0.8f, 1f, 0.8f)
                horizontalLineToRelative(3f)
                close()
            }
        }.build()
        return _DataWaterfall20!!
    }

@Suppress("ObjectPropertyName")
private var _DataWaterfall20: ImageVector? = null
