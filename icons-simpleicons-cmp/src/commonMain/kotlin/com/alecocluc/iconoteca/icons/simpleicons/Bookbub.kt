package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Bookbub: ImageVector
    get() {
        if (_Bookbub != null) {
            return _Bookbub!!
        }
        _Bookbub = ImageVector.Builder(
            name = "Bookbub",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 20f)
                verticalLineTo(4f)
                horizontalLineToRelative(5.4f)
                curveToRelative(1.6f, 0f, 2.8f, 0.3f, 3.8f, 1f)
                curveToRelative(0.9f, 0.7f, 1.4f, 1.6f, 1.4f, 2.7f)
                curveToRelative(0f, 0.8f, -0.3f, 1.6f, -0.8f, 2.3f)
                curveToRelative(-0.6f, 0.7f, -1.3f, 1.2f, -2.2f, 1.4f)
                curveToRelative(1.1f, 0.1f, 2f, 0.6f, 2.7f, 1.3f)
                curveToRelative(0.7f, 0.7f, 1f, 1.6f, 1f, 2.6f)
                curveToRelative(0f, 1.4f, -0.5f, 2.6f, -1.5f, 3.4f)
                curveToRelative(-1f, 0.9f, -2.4f, 1.3f, -4.1f, 1.3f)
                horizontalLineTo(0f)
                close()
                moveTo(3f, 6.4f)
                verticalLineToRelative(4.2f)
                horizontalLineToRelative(1.7f)
                curveToRelative(0.8f, 0f, 1.5f, -0.2f, 1.9f, -0.6f)
                curveToRelative(0.4f, -0.4f, 0.7f, -1f, 0.7f, -1.7f)
                curveToRelative(0f, -1.3f, -0.9f, -1.9f, -2.7f, -1.9f)
                horizontalLineTo(3f)
                close()
                moveTo(3f, 13f)
                verticalLineToRelative(4.7f)
                horizontalLineToRelative(2.1f)
                curveToRelative(0.9f, 0f, 1.6f, -0.2f, 2.1f, -0.6f)
                curveToRelative(0.5f, -0.5f, 0.8f, -1.1f, 0.8f, -1.9f)
                curveTo(8f, 13.7f, 7f, 13f, 5f, 13f)
                horizontalLineTo(3f)
                close()
                moveToRelative(9.7f, 7f)
                verticalLineTo(4f)
                horizontalLineToRelative(5.4f)
                curveToRelative(1.6f, 0f, 2.8f, 0.3f, 3.8f, 1f)
                curveToRelative(0.9f, 0.7f, 1.4f, 1.6f, 1.4f, 2.7f)
                curveToRelative(0f, 0.8f, -0.3f, 1.6f, -0.8f, 2.3f)
                curveToRelative(-0.6f, 0.7f, -1.3f, 1.2f, -2.2f, 1.4f)
                curveToRelative(1.1f, 0.1f, 2f, 0.6f, 2.7f, 1.3f)
                curveToRelative(0.7f, 0.7f, 1f, 1.6f, 1f, 2.6f)
                curveToRelative(0f, 1.4f, -0.5f, 2.6f, -1.5f, 3.4f)
                curveToRelative(-1f, 0.9f, -2.4f, 1.3f, -4.1f, 1.3f)
                horizontalLineToRelative(-5.7f)
                close()
                moveToRelative(3f, -13.6f)
                verticalLineToRelative(4.2f)
                horizontalLineToRelative(1.7f)
                curveToRelative(0.8f, 0f, 1.5f, -0.2f, 1.9f, -0.6f)
                reflectiveCurveToRelative(0.7f, -1f, 0.7f, -1.7f)
                curveToRelative(0f, -1.3f, -0.9f, -1.9f, -2.7f, -1.9f)
                horizontalLineToRelative(-1.6f)
                close()
                moveToRelative(0f, 6.6f)
                verticalLineToRelative(4.7f)
                horizontalLineToRelative(2.1f)
                curveToRelative(0.9f, 0f, 1.6f, -0.2f, 2.1f, -0.6f)
                curveToRelative(0.5f, -0.4f, 0.7f, -1f, 0.7f, -1.8f)
                curveToRelative(0f, -1.5f, -1f, -2.3f, -3f, -2.3f)
                horizontalLineToRelative(-1.9f)
                close()
            }
        }.build()
        return _Bookbub!!
    }

@Suppress("ObjectPropertyName")
private var _Bookbub: ImageVector? = null
