package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LocationAdd16: ImageVector
    get() {
        if (_LocationAdd16 != null) {
            return _LocationAdd16!!
        }
        _LocationAdd16 = ImageVector.Builder(
            name = "LocationAdd16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 4f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(6f)
                horizontalLineTo(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(7f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(1.5f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(6f, 3f)
                curveToRelative(0f, 2.87f, -3.1f, 6.02f, -4.84f, 7.56f)
                curveToRelative(-0.67f, 0.59f, -1.65f, 0.59f, -2.32f, 0f)
                curveTo(5.1f, 13.02f, 2f, 9.87f, 2f, 7f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, 0f)
                close()
                moveToRelative(-1f, 0f)
                arcTo(5f, 5f, 0f, false, false, 3f, 7f)
                curveToRelative(0f, 1.1f, 0.61f, 2.4f, 1.57f, 3.68f)
                arcToRelative(21.38f, 21.38f, 0f, false, false, 2.93f, 3.13f)
                curveToRelative(0.3f, 0.25f, 0.7f, 0.25f, 1f, 0f)
                curveToRelative(0.84f, -0.75f, 2f, -1.87f, 2.93f, -3.13f)
                curveTo(12.39f, 9.4f, 13f, 8.11f, 13f, 7f)
                close()
            }
        }.build()
        return _LocationAdd16!!
    }

@Suppress("ObjectPropertyName")
private var _LocationAdd16: ImageVector? = null
