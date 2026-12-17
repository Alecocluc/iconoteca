package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.MobileOff: ImageVector
    get() {
        if (_MobileOff != null) {
            return _MobileOff!!
        }
        _MobileOff = ImageVector.Builder(
            name = "MobileOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 16.44f)
                lineTo(3.61f, 3.05f)
                arcTo(0.996f, 0.996f, 0f, true, false, 2.2f, 4.46f)
                lineTo(5f, 7.27f)
                verticalLineTo(21f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(10f)
                curveToRelative(1.02f, 0f, 1.85f, -0.77f, 1.98f, -1.75f)
                lineTo(20f, 22.27f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(19f, 18.44f)
                lineToRelative(-2f, -2f)
                close()
                moveTo(7f, 19f)
                verticalLineTo(9.27f)
                lineTo(16.73f, 19f)
                horizontalLineTo(7f)
                close()
                moveTo(17f, 5f)
                verticalLineToRelative(8.61f)
                lineToRelative(2f, 2f)
                verticalLineTo(3f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(7f)
                curveToRelative(-0.71f, 0f, -1.33f, 0.37f, -1.68f, 0.93f)
                lineTo(8.39f, 5f)
                horizontalLineTo(17f)
                close()
            }
        }.build()
        return _MobileOff!!
    }

@Suppress("ObjectPropertyName")
private var _MobileOff: ImageVector? = null
