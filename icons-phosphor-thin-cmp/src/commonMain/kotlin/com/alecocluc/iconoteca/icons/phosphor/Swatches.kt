package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Swatches: ImageVector
    get() {
        if (_Swatches != null) {
            return _Swatches!!
        }
        _Swatches = ImageVector.Builder(
            name = "Swatches",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(227.27f, 152.07f)
                lineTo(208.19f, 99.85f)
                arcToRelative(12f, 12f, 0f, false, false, -15.34f, -7.13f)
                lineToRelative(-74.3f, 26.92f)
                lineToRelative(13.27f, -75.83f)
                arcToRelative(12f, 12f, 0f, false, false, -9.68f, -13.9f)
                lineTo(67.47f, 20.19f)
                arcToRelative(11.75f, 11.75f, 0f, false, false, -8.89f, 2f)
                arcToRelative(11.9f, 11.9f, 0f, false, false, -4.94f, 7.77f)
                lineToRelative(-25f, 143.13f)
                arcTo(40f, 40f, 0f, false, false, 60.8f, 219.39f)
                arcTo(42.68f, 42.68f, 0f, false, false, 68f, 220f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(156.19f)
                arcTo(14f, 14f, 0f, false, false, 227.27f, 152.07f)
                close()
                moveToRelative(-31.7f, -51.83f)
                arcToRelative(4f, 4f, 0f, false, true, 5.1f, 2.36f)
                lineToRelative(19.09f, 52.21f)
                arcToRelative(3.9f, 3.9f, 0f, false, true, -0.13f, 3f)
                arcToRelative(3.94f, 3.94f, 0f, false, true, -2.24f, 2f)
                lineTo(100.78f, 202.11f)
                arcToRelative(40f, 40f, 0f, false, false, 6f, -15.17f)
                lineTo(117f, 128.73f)
                close()
                moveTo(85.75f, 206.29f)
                arcToRelative(31.25f, 31.25f, 0f, false, true, -23.55f, 5.22f)
                arcToRelative(32f, 32f, 0f, false, true, -25.71f, -37.08f)
                lineToRelative(25f, -143.13f)
                arcToRelative(4f, 4f, 0f, false, true, 1.64f, -2.59f)
                arcTo(3.85f, 3.85f, 0f, false, true, 65.38f, 28f)
                arcToRelative(4f, 4f, 0f, false, true, 0.69f, 0.06f)
                lineToRelative(54.67f, 9.73f)
                arcToRelative(4f, 4f, 0f, false, true, 3.2f, 4.64f)
                lineToRelative(-25f, 143.13f)
                horizontalLineToRelative(0f)
                arcTo(31.79f, 31.79f, 0f, false, true, 85.75f, 206.29f)
                close()
                moveTo(220f, 208f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(97f)
                lineToRelative(123f, -44.59f)
                close()
                moveTo(76f, 180f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 76f, 180f)
                close()
            }
        }.build()
        return _Swatches!!
    }

@Suppress("ObjectPropertyName")
private var _Swatches: ImageVector? = null
