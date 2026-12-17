package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PersonSimple: ImageVector
    get() {
        if (_PersonSimple != null) {
            return _PersonSimple!!
        }
        _PersonSimple = ImageVector.Builder(
            name = "PersonSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(227.43f, 130.06f)
                arcToRelative(4f, 4f, 0f, false, true, -5.49f, 1.37f)
                curveToRelative(-0.38f, -0.23f, -37.87f, -22.29f, -89.94f, -23.38f)
                verticalLineToRelative(42.43f)
                lineToRelative(63f, 70.86f)
                arcToRelative(4f, 4f, 0f, false, true, -6f, 5.32f)
                lineTo(128f, 158f)
                lineTo(67f, 226.66f)
                arcToRelative(4f, 4f, 0f, false, true, -6f, -5.32f)
                lineToRelative(63f, -70.86f)
                verticalLineTo(108.05f)
                curveToRelative(-52.07f, 1.09f, -89.56f, 23.15f, -89.94f, 23.38f)
                arcToRelative(4f, 4f, 0f, false, true, -4.12f, -6.86f)
                curveToRelative(1.67f, -1f, 41.6f, -24.57f, 98.06f, -24.57f)
                reflectiveCurveToRelative(96.39f, 23.57f, 98.06f, 24.57f)
                arcTo(4f, 4f, 0f, false, true, 227.43f, 130.06f)
                close()
                moveTo(100f, 48f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, 28f)
                arcTo(28f, 28f, 0f, false, true, 100f, 48f)
                close()
                moveToRelative(8f, 0f)
                arcToRelative(20f, 20f, 0f, true, false, 20f, -20f)
                arcTo(20f, 20f, 0f, false, false, 108f, 48f)
                close()
            }
        }.build()
        return _PersonSimple!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSimple: ImageVector? = null
