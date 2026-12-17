package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Mdx: ImageVector
    get() {
        if (_Mdx != null) {
            return _Mdx!!
        }
        _Mdx = ImageVector.Builder(
            name = "Mdx",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0.79f, 7.12f)
                horizontalLineToRelative(22.42f)
                curveToRelative(0.436f, 0f, 0.79f, 0.355f, 0.79f, 0.792f)
                verticalLineToRelative(8.176f)
                curveToRelative(0f, 0.436f, -0.354f, 0.79f, -0.79f, 0.79f)
                horizontalLineTo(0.79f)
                arcToRelative(0.79f, 0.79f, 0f, false, true, -0.79f, -0.79f)
                verticalLineTo(7.912f)
                arcToRelative(0.79f, 0.79f, 0f, false, true, 0.79f, -0.791f)
                verticalLineTo(7.12f)
                close()
                moveToRelative(2.507f, 7.605f)
                verticalLineToRelative(-3.122f)
                lineToRelative(1.89f, 1.89f)
                lineTo(7.12f, 11.56f)
                verticalLineToRelative(3.122f)
                horizontalLineToRelative(1.055f)
                verticalLineToRelative(-5.67f)
                lineToRelative(-2.99f, 2.99f)
                lineTo(2.24f, 9.056f)
                verticalLineToRelative(5.67f)
                horizontalLineToRelative(1.055f)
                verticalLineToRelative(-0.001f)
                close()
                moveToRelative(8.44f, -1.845f)
                lineToRelative(-1.474f, -1.473f)
                lineToRelative(-0.746f, 0.746f)
                lineToRelative(2.747f, 2.747f)
                lineToRelative(2.745f, -2.747f)
                lineToRelative(-0.746f, -0.746f)
                lineToRelative(-1.473f, 1.473f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-1.054f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(10.041f, 0.987f)
                lineToRelative(-2.175f, -2.175f)
                lineToRelative(2.22f, -2.22f)
                lineToRelative(-0.746f, -0.746f)
                lineToRelative(-2.22f, 2.22f)
                lineToRelative(-2.22f, -2.22f)
                lineToRelative(-0.747f, 0.746f)
                lineToRelative(2.22f, 2.22f)
                lineToRelative(-2.176f, 2.177f)
                lineToRelative(0.746f, 0.746f)
                lineToRelative(2.177f, -2.177f)
                lineToRelative(2.176f, 2.175f)
                lineToRelative(0.745f, -0.746f)
                close()
            }
        }.build()
        return _Mdx!!
    }

@Suppress("ObjectPropertyName")
private var _Mdx: ImageVector? = null
