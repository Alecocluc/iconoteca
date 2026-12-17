package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Duplicati: ImageVector
    get() {
        if (_Duplicati != null) {
            return _Duplicati!!
        }
        _Duplicati = ImageVector.Builder(
            name = "Duplicati",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.571f, 1.286f)
                arcTo(1.72f, 1.72f, 0f, false, false, 6.857f, 3f)
                verticalLineToRelative(10.286f)
                curveToRelative(0f, 0.634f, 0.353f, 1.183f, 0.868f, 1.48f)
                curveToRelative(0.251f, 0.144f, 0.538f, 0.234f, 0.846f, 0.234f)
                horizontalLineToRelative(13.715f)
                arcTo(1.72f, 1.72f, 0f, false, false, 24f, 13.286f)
                verticalLineTo(3f)
                arcToRelative(1.72f, 1.72f, 0f, false, false, -1.714f, -1.714f)
                close()
                moveToRelative(0.56f, 12.087f)
                close()
                moveToRelative(3.166f, 0f)
                close()
                moveToRelative(-10.583f, -0.087f)
                arcTo(1.72f, 1.72f, 0f, false, false, 0f, 15f)
                verticalLineToRelative(6f)
                arcToRelative(1.72f, 1.72f, 0f, false, false, 1.714f, 1.714f)
                horizontalLineToRelative(8.572f)
                arcToRelative(1.715f, 1.715f, 0f, false, false, 1.473f, -0.857f)
                curveToRelative(0.148f, -0.253f, 0.241f, -0.544f, 0.241f, -0.857f)
                verticalLineToRelative(-4.286f)
                horizontalLineTo(8.571f)
                curveToRelative(-0.296f, 0f, -0.582f, -0.042f, -0.857f, -0.114f)
                arcToRelative(3.439f, 3.439f, 0f, false, true, -2.571f, -3.314f)
                close()
                moveToRelative(18f, 3.428f)
                horizontalLineToRelative(-6f)
                verticalLineTo(21f)
                horizontalLineTo(18f)
                arcToRelative(1.72f, 1.72f, 0f, false, false, 1.714f, -1.714f)
                close()
            }
        }.build()
        return _Duplicati!!
    }

@Suppress("ObjectPropertyName")
private var _Duplicati: ImageVector? = null
