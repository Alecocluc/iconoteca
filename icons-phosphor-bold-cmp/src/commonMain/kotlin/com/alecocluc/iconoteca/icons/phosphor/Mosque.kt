package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Mosque: ImageVector
    get() {
        if (_Mosque != null) {
            return _Mosque!!
        }
        _Mosque = ImageVector.Builder(
            name = "Mosque",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 124f)
                arcToRelative(32f, 32f, 0f, false, false, -8.06f, 1f)
                curveToRelative(-1.29f, -41.54f, -29.35f, -62.32f, -50f, -77.58f)
                curveTo(150.18f, 38.73f, 140f, 31.21f, 140f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                curveToRelative(0f, 7.21f, -10.18f, 14.73f, -22f, 23.45f)
                curveToRelative(-20.63f, 15.26f, -48.69f, 36f, -50f, 77.58f)
                arcTo(32f, 32f, 0f, false, false, 4f, 156f)
                verticalLineToRelative(52f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(240f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(156f)
                arcTo(32f, 32f, 0f, false, false, 220f, 124f)
                close()
                moveTo(44f, 196f)
                horizontalLineTo(28f)
                verticalLineTo(156f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveTo(108.31f, 66.74f)
                curveToRelative(7f, -5.14f, 14f, -10.36f, 19.69f, -16.27f)
                curveToRelative(5.68f, 5.91f, 12.74f, 11.13f, 19.69f, 16.27f)
                curveTo(164.8f, 79.4f, 182.4f, 92.44f, 186.9f, 116f)
                horizontalLineTo(69.1f)
                curveTo(73.6f, 92.44f, 91.2f, 79.4f, 108.31f, 66.74f)
                close()
                moveTo(188f, 196f)
                horizontalLineTo(164f)
                verticalLineTo(168f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(28f)
                horizontalLineTo(116f)
                verticalLineTo(168f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(28f)
                horizontalLineTo(68f)
                verticalLineTo(140f)
                horizontalLineTo(188f)
                close()
                moveToRelative(40f, 0f)
                horizontalLineTo(212f)
                verticalLineTo(156f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
            }
        }.build()
        return _Mosque!!
    }

@Suppress("ObjectPropertyName")
private var _Mosque: ImageVector? = null
