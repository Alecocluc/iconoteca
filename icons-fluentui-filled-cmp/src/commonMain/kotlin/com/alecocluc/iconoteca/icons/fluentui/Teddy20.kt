package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Teddy20: ImageVector
    get() {
        if (_Teddy20 != null) {
            return _Teddy20!!
        }
        _Teddy20 = ImageVector.Builder(
            name = "Teddy20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 3f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -2.85f, 5.53f)
                arcToRelative(7.92f, 7.92f, 0f, false, true, 5.5f, -4.32f)
                arcTo(3.5f, 3.5f, 0f, false, false, 5.5f, 3f)
                close()
                moveTo(18f, 6.5f)
                curveToRelative(0f, 0.76f, -0.24f, 1.46f, -0.65f, 2.03f)
                arcToRelative(7.92f, 7.92f, 0f, false, false, -5.5f, -4.32f)
                arcTo(3.5f, 3.5f, 0f, false, true, 18f, 6.5f)
                close()
                moveToRelative(-15f, 5f)
                curveTo(3f, 7.87f, 6.17f, 5f, 10f, 5f)
                reflectiveCurveToRelative(7f, 2.87f, 7f, 6.5f)
                arcToRelative(6.2f, 6.2f, 0f, false, true, -1.76f, 4.31f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -10.48f, 0f)
                arcTo(6.2f, 6.2f, 0f, false, true, 3f, 11.5f)
                close()
                moveToRelative(8.33f, 1.7f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 3.07f, 3.35f)
                arcTo(7.33f, 7.33f, 0f, false, true, 10f, 18f)
                curveToRelative(-1.66f, 0f, -3.2f, -0.54f, -4.4f, -1.45f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 3.07f, -3.35f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.66f, 0f)
                close()
            }
        }.build()
        return _Teddy20!!
    }

@Suppress("ObjectPropertyName")
private var _Teddy20: ImageVector? = null
