package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Nativescript: ImageVector
    get() {
        if (_Nativescript != null) {
            return _Nativescript!!
        }
        _Nativescript = ImageVector.Builder(
            name = "Nativescript",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.77f, 1.76f)
                arcTo(5.68f, 5.68f, 0f, false, true, 5.8f, 0f)
                horizontalLineToRelative(12.6f)
                curveToRelative(1.37f, 0f, 2.65f, 0.6f, 3.83f, 1.76f)
                arcTo(5.43f, 5.43f, 0f, false, true, 24f, 5.7f)
                verticalLineToRelative(12.77f)
                curveToRelative(0f, 1.34f, -0.56f, 2.58f, -1.68f, 3.73f)
                arcTo(5.77f, 5.77f, 0f, false, true, 18.25f, 24f)
                horizontalLineTo(5.87f)
                arcToRelative(6.3f, 6.3f, 0f, false, true, -4.1f, -1.57f)
                curveTo(0.69f, 21.45f, 0.1f, 20.03f, 0f, 18.13f)
                verticalLineTo(5.73f)
                arcToRelative(5.21f, 5.21f, 0f, false, true, 1.77f, -3.97f)
                close()
                moveToRelative(6.25f, 8.3f)
                lineToRelative(7.93f, 10.06f)
                horizontalLineToRelative(2.12f)
                curveToRelative(0.49f, -0.06f, 0.88f, -0.2f, 1.17f, -0.43f)
                curveToRelative(0.3f, -0.23f, 0.5f, -0.56f, 0.64f, -1f)
                verticalLineToRelative(-4.94f)
                curveToRelative(0.08f, -0.95f, 0.67f, -1.54f, 1.77f, -1.75f)
                curveToRelative(-1.1f, -0.4f, -1.69f, -1.02f, -1.77f, -1.86f)
                verticalLineTo(5.42f)
                curveToRelative(-0.12f, -0.44f, -0.33f, -0.8f, -0.64f, -1.07f)
                arcToRelative(1.83f, 1.83f, 0f, false, false, -1.09f, -0.47f)
                horizontalLineTo(16f)
                verticalLineToRelative(10.2f)
                lineTo(8.02f, 3.87f)
                horizontalLineTo(5.79f)
                curveToRelative(-0.56f, 0.1f, -0.97f, 0.3f, -1.25f, 0.6f)
                reflectiveCurveTo(4.08f, 5.25f, 4f, 5.9f)
                verticalLineToRelative(4.85f)
                curveToRelative(-0.35f, 0.69f, -0.9f, 1.1f, -1.65f, 1.25f)
                curveToRelative(0.85f, 0.16f, 1.4f, 0.61f, 1.65f, 1.36f)
                verticalLineToRelative(4.77f)
                curveToRelative(0.02f, 0.55f, 0.2f, 1f, 0.54f, 1.37f)
                curveToRelative(0.33f, 0.36f, 0.7f, 0.53f, 1.1f, 0.5f)
                horizontalLineTo(8f)
                lineToRelative(0.02f, -9.94f)
                close()
            }
        }.build()
        return _Nativescript!!
    }

@Suppress("ObjectPropertyName")
private var _Nativescript: ImageVector? = null
