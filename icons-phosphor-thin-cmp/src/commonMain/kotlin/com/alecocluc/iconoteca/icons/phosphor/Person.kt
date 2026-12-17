package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Person: ImageVector
    get() {
        if (_Person != null) {
            return _Person!!
        }
        _Person = ImageVector.Builder(
            name = "Person",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 68f)
                arcToRelative(28f, 28f, 0f, true, false, -28f, -28f)
                arcTo(28f, 28f, 0f, false, false, 128f, 68f)
                close()
                moveToRelative(0f, -48f)
                arcToRelative(20f, 20f, 0f, true, true, -20f, 20f)
                arcTo(20f, 20f, 0f, false, true, 128f, 20f)
                close()
                moveToRelative(87.42f, 116.78f)
                lineToRelative(-45.25f, -51.3f)
                arcToRelative(28f, 28f, 0f, false, false, -21f, -9.48f)
                horizontalLineTo(106.83f)
                arcToRelative(28f, 28f, 0f, false, false, -21f, 9.48f)
                lineToRelative(-45.25f, 51.3f)
                arcToRelative(16f, 16f, 0f, false, false, 22.56f, 22.69f)
                lineTo(89f, 138.7f)
                lineToRelative(-19.7f, 74.88f)
                arcToRelative(16f, 16f, 0f, false, false, 29.08f, 13.35f)
                lineTo(128f, 176f)
                lineToRelative(29.58f, 51f)
                arcToRelative(16f, 16f, 0f, false, false, 29.08f, -13.35f)
                lineTo(167f, 138.7f)
                lineToRelative(25.9f, 20.77f)
                arcToRelative(16f, 16f, 0f, false, false, 22.56f, -22.69f)
                close()
                moveToRelative(-5.76f, 16.87f)
                arcToRelative(8f, 8f, 0f, false, true, -11.31f, 0f)
                arcToRelative(3.11f, 3.11f, 0f, false, false, -0.33f, -0.29f)
                lineToRelative(-35.51f, -28.48f)
                arcToRelative(4f, 4f, 0f, false, false, -6.38f, 4.13f)
                lineTo(179f, 215.94f)
                arcToRelative(4.12f, 4.12f, 0f, false, false, 0.24f, 0.67f)
                arcToRelative(8f, 8f, 0f, true, true, -14.5f, 6.76f)
                curveToRelative(-0.05f, -0.11f, -0.11f, -0.21f, -0.17f, -0.32f)
                lineTo(131.46f, 166f)
                arcToRelative(4f, 4f, 0f, false, false, -6.92f, 0f)
                lineTo(91.42f, 223.05f)
                curveToRelative(-0.06f, 0.11f, -0.12f, 0.21f, -0.17f, 0.32f)
                arcToRelative(8f, 8f, 0f, true, true, -14.5f, -6.76f)
                arcToRelative(4.12f, 4.12f, 0f, false, false, 0.24f, -0.67f)
                lineTo(99.87f, 129f)
                arcToRelative(4f, 4f, 0f, false, false, -6.38f, -4.13f)
                lineTo(58f, 153.36f)
                arcToRelative(3.11f, 3.11f, 0f, false, false, -0.33f, 0.29f)
                arcToRelative(8f, 8f, 0f, false, true, -11.31f, -11.31f)
                lineToRelative(0.17f, -0.18f)
                lineTo(91.83f, 90.77f)
                arcToRelative(20f, 20f, 0f, false, true, 15f, -6.77f)
                horizontalLineToRelative(42.34f)
                arcToRelative(20f, 20f, 0f, false, true, 15f, 6.77f)
                lineToRelative(45.32f, 51.39f)
                lineToRelative(0.17f, 0.18f)
                arcTo(8f, 8f, 0f, false, true, 209.66f, 153.65f)
                close()
            }
        }.build()
        return _Person!!
    }

@Suppress("ObjectPropertyName")
private var _Person: ImageVector? = null
