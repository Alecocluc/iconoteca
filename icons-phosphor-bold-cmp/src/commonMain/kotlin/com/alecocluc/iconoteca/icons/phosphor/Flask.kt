package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Flask: ImageVector
    get() {
        if (_Flask != null) {
            return _Flask!!
        }
        _Flask = ImageVector.Builder(
            name = "Flask",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(225.15f, 197.71f)
                lineTo(164f, 95.81f)
                verticalLineTo(44f)
                horizontalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(4f)
                verticalLineTo(95.81f)
                lineTo(30.85f, 197.71f)
                arcTo(20f, 20f, 0f, false, false, 48f, 228f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 17.15f, -30.29f)
                close()
                moveTo(140f, 44f)
                verticalLineTo(99.14f)
                arcToRelative(12f, 12f, 0f, false, false, 1.71f, 6.17f)
                lineToRelative(35.13f, 58.54f)
                curveToRelative(-10.79f, 0.86f, -25.15f, -1.31f, -43.42f, -10.56f)
                curveToRelative(-14f, -7.08f, -27.46f, -11.33f, -40.27f, -12.76f)
                lineToRelative(21.14f, -35.22f)
                arcTo(12f, 12f, 0f, false, false, 116f, 99.14f)
                verticalLineTo(44f)
                close()
                moveTo(55.06f, 204f)
                lineTo(79f, 164.19f)
                curveToRelative(13f, -1.11f, 27.62f, 2.42f, 43.62f, 10.52f)
                curveToRelative(19.61f, 9.92f, 36.25f, 13.31f, 49.85f, 13.31f)
                arcTo(75.44f, 75.44f, 0f, false, false, 190.11f, 186f)
                lineToRelative(10.83f, 18f)
                close()
            }
        }.build()
        return _Flask!!
    }

@Suppress("ObjectPropertyName")
private var _Flask: ImageVector? = null
