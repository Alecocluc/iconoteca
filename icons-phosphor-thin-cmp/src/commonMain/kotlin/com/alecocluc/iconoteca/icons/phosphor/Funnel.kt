package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Funnel: ImageVector
    get() {
        if (_Funnel != null) {
            return _Funnel!!
        }
        _Funnel = ImageVector.Builder(
            name = "Funnel",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(227f, 51.15f)
                arcTo(11.85f, 11.85f, 0f, false, false, 216f, 44f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, -8.88f, 20.07f)
                lineToRelative(0.05f, 0.05f)
                lineToRelative(67.73f, 72.31f)
                arcToRelative(4f, 4f, 0f, false, true, 1.08f, 2.74f)
                verticalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 18.66f, 10f)
                lineToRelative(32f, -21.33f)
                arcToRelative(12f, 12f, 0f, false, false, 5.35f, -10f)
                verticalLineTo(139.17f)
                arcToRelative(4f, 4f, 0f, false, true, 1.08f, -2.74f)
                lineToRelative(67.78f, -72.36f)
                arcTo(11.85f, 11.85f, 0f, false, false, 227f, 51.15f)
                close()
                moveToRelative(-8f, 7.5f)
                lineTo(151.24f, 131f)
                arcToRelative(12f, 12f, 0f, false, false, -3.24f, 8.21f)
                verticalLineToRelative(55.49f)
                arcToRelative(4f, 4f, 0f, false, true, -1.78f, 3.33f)
                lineToRelative(-32f, 21.33f)
                arcTo(4f, 4f, 0f, false, true, 108f, 216f)
                verticalLineTo(139.17f)
                arcToRelative(12f, 12f, 0f, false, false, -3.24f, -8.21f)
                lineTo(37.05f, 58.67f)
                arcTo(4f, 4f, 0f, false, true, 40f, 52f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, 3f, 6.65f)
                close()
            }
        }.build()
        return _Funnel!!
    }

@Suppress("ObjectPropertyName")
private var _Funnel: ImageVector? = null
