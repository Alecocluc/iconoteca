package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Libreofficedraw: ImageVector
    get() {
        if (_Libreofficedraw != null) {
            return _Libreofficedraw!!
        }
        _Libreofficedraw = ImageVector.Builder(
            name = "Libreofficedraw",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 0f)
                curveTo(3.338f, 0f, 2f, 1.338f, 2f, 3f)
                verticalLineToRelative(18f)
                curveToRelative(0f, 1.662f, 1.338f, 3f, 3f, 3f)
                horizontalLineToRelative(14f)
                curveToRelative(1.662f, 0f, 3f, -1.338f, 3f, -3f)
                verticalLineTo(9f)
                lineToRelative(-9f, -9f)
                horizontalLineTo(5f)
                close()
                moveToRelative(1f, 12f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                curveToRelative(1.6f, 0f, 2.897f, 1.257f, 2.984f, 2.837f)
                lineTo(11.5f, 11f)
                lineToRelative(-2.298f, 3.98f)
                curveToRelative(-0.068f, 0.004f, -0.133f, 0.02f, -0.203f, 0.02f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                close()
                moveToRelative(3.191f, 5f)
                lineToRelative(2.31f, -4f)
                lineToRelative(2.31f, 4f)
                horizontalLineTo(9.19f)
                close()
                moveTo(18f, 16f)
                horizontalLineToRelative(-3.613f)
                lineTo(13f, 13.597f)
                verticalLineTo(11f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(4f, -16f)
                verticalLineToRelative(7f)
                lineToRelative(-7f, -7f)
                horizontalLineToRelative(7f)
                close()
                moveToRelative(-5f, 15f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                close()
            }
        }.build()
        return _Libreofficedraw!!
    }

@Suppress("ObjectPropertyName")
private var _Libreofficedraw: ImageVector? = null
