package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Pytest: ImageVector
    get() {
        if (_Pytest != null) {
            return _Pytest!!
        }
        _Pytest = ImageVector.Builder(
            name = "Pytest",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.6152f, 0f)
                verticalLineToRelative(0.8867f)
                horizontalLineToRelative(3.8399f)
                verticalLineTo(0f)
                close()
                moveToRelative(5.0215f, 0f)
                verticalLineToRelative(0.8867f)
                horizontalLineToRelative(3.8418f)
                verticalLineTo(0f)
                close()
                moveToRelative(4.957f, 0f)
                verticalLineToRelative(0.8867f)
                horizontalLineToRelative(3.8418f)
                verticalLineTo(0f)
                close()
                moveToRelative(4.9356f, 0f)
                verticalLineToRelative(0.8867f)
                horizontalLineToRelative(3.8418f)
                verticalLineTo(0f)
                close()
                moveTo(2.4473f, 1.8945f)
                arcToRelative(0.935f, 0.935f, 0f, false, false, -0.9356f, 0.9356f)
                curveToRelative(0f, 0.517f, 0.4185f, 0.9375f, 0.9356f, 0.9375f)
                horizontalLineToRelative(19.1054f)
                curveToRelative(0.5171f, 0f, 0.9356f, -0.4204f, 0.9356f, -0.9375f)
                arcToRelative(0.935f, 0.935f, 0f, false, false, -0.9356f, -0.9356f)
                close()
                moveToRelative(0.168f, 2.8477f)
                verticalLineTo(24f)
                horizontalLineTo(6.455f)
                verticalLineTo(4.7422f)
                close()
                moveToRelative(5.0214f, 0f)
                verticalLineTo(20.543f)
                horizontalLineToRelative(3.8418f)
                verticalLineTo(4.7422f)
                close()
                moveToRelative(4.957f, 0f)
                verticalLineTo(15.291f)
                horizontalLineToRelative(3.8497f)
                verticalLineTo(4.7422f)
                close()
                moveToRelative(4.9356f, 0f)
                verticalLineToRelative(6.4941f)
                horizontalLineToRelative(3.8418f)
                verticalLineTo(4.7422f)
                close()
            }
        }.build()
        return _Pytest!!
    }

@Suppress("ObjectPropertyName")
private var _Pytest: ImageVector? = null
