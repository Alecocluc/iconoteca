package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.F1: ImageVector
    get() {
        if (_F1 != null) {
            return _F1!!
        }
        _F1 = ImageVector.Builder(
            name = "F1",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.6f, 11.24f)
                horizontalLineToRelative(7.91f)
                lineTo(19.75f, 9f)
                horizontalLineTo(9.39f)
                curveToRelative(-2.85f, 0f, -3.62f, 0.34f, -5.17f, 1.81f)
                curveTo(2.71f, 12.3f, 0f, 15f, 0f, 15f)
                horizontalLineToRelative(3.38f)
                curveToRelative(0.77f, -0.75f, 2.2f, -2.13f, 2.85f, -2.75f)
                curveToRelative(0.92f, -0.87f, 1.37f, -1.01f, 3.37f, -1.01f)
                close()
                moveTo(20.39f, 9f)
                lineToRelative(-6f, 6f)
                horizontalLineTo(18f)
                lineToRelative(6f, -6f)
                horizontalLineToRelative(-3.61f)
                close()
                moveToRelative(-3.25f, 2.61f)
                horizontalLineTo(9.88f)
                curveToRelative(-2.22f, 0f, -2.6f, 0.12f, -3.55f, 1.07f)
                curveTo(5.44f, 13.57f, 4f, 15f, 4f, 15f)
                horizontalLineToRelative(3.15f)
                lineToRelative(0.75f, -0.75f)
                curveToRelative(0.49f, -0.49f, 0.75f, -0.55f, 1.78f, -0.55f)
                horizontalLineToRelative(5.37f)
                lineToRelative(2.09f, -2.09f)
                close()
            }
        }.build()
        return _F1!!
    }

@Suppress("ObjectPropertyName")
private var _F1: ImageVector? = null
