package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Gift: ImageVector
    get() {
        if (_Gift != null) {
            return _Gift!!
        }
        _Gift = ImageVector.Builder(
            name = "Gift",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 76f)
                horizontalLineTo(166.81f)
                arcToRelative(50.54f, 50.54f, 0f, false, false, 12.63f, -8f)
                arcTo(25.53f, 25.53f, 0f, false, false, 188f, 49.44f)
                arcTo(28.62f, 28.62f, 0f, false, false, 158.56f, 20f)
                arcTo(25.53f, 25.53f, 0f, false, false, 140f, 28.56f)
                curveToRelative(-5.91f, 6.67f, -9.63f, 15.36f, -12f, 23.69f)
                curveToRelative(-2.35f, -8.33f, -6.07f, -17f, -12f, -23.69f)
                arcTo(25.53f, 25.53f, 0f, false, false, 97.44f, 20f)
                arcTo(28.62f, 28.62f, 0f, false, false, 68f, 49.44f)
                arcTo(25.53f, 25.53f, 0f, false, false, 76.56f, 68f)
                arcToRelative(50.54f, 50.54f, 0f, false, false, 12.63f, 8f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 88f)
                verticalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(68f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(132f)
                horizontalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(88f)
                arcTo(12f, 12f, 0f, false, false, 216f, 76f)
                close()
                moveTo(146f, 33.86f)
                arcTo(17.59f, 17.59f, 0f, false, true, 158.8f, 28f)
                horizontalLineToRelative(0.61f)
                arcTo(20.62f, 20.62f, 0f, false, true, 180f, 49.2f)
                arcTo(17.6f, 17.6f, 0f, false, true, 174.14f, 62f)
                curveToRelative(-12.09f, 10.7f, -33.07f, 13.21f, -42f, 13.79f)
                curveTo(132.76f, 66.93f, 135.26f, 46f, 146f, 33.86f)
                close()
                moveTo(76f, 49.2f)
                arcTo(20.62f, 20.62f, 0f, false, true, 96.59f, 28f)
                horizontalLineToRelative(0.61f)
                arcTo(17.59f, 17.59f, 0f, false, true, 110f, 33.86f)
                curveToRelative(10.71f, 12.09f, 13.21f, 33.07f, 13.79f, 42f)
                curveToRelative(-8.89f, -0.58f, -29.87f, -3.09f, -42f, -13.79f)
                arcTo(17.6f, 17.6f, 0f, false, true, 76f, 49.2f)
                close()
                moveTo(36f, 120f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(84f)
                verticalLineToRelative(40f)
                horizontalLineTo(40f)
                arcTo(4f, 4f, 0f, false, true, 36f, 120f)
                close()
                moveToRelative(16f, 80f)
                verticalLineTo(132f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(72f)
                horizontalLineTo(56f)
                arcTo(4f, 4f, 0f, false, true, 52f, 200f)
                close()
                moveToRelative(152f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(132f)
                verticalLineTo(132f)
                horizontalLineToRelative(72f)
                close()
                moveToRelative(16f, -80f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(132f)
                verticalLineTo(84f)
                horizontalLineToRelative(84f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
            }
        }.build()
        return _Gift!!
    }

@Suppress("ObjectPropertyName")
private var _Gift: ImageVector? = null
