package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Flask: ImageVector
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
                moveTo(218.27f, 201.83f)
                lineTo(156f, 98f)
                verticalLineTo(36f)
                horizontalLineToRelative(12f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(12f)
                verticalLineTo(98f)
                lineTo(37.73f, 201.83f)
                arcTo(12f, 12f, 0f, false, false, 48f, 220f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 10.29f, -18.17f)
                close()
                moveTo(107.43f, 101.2f)
                arcToRelative(4.07f, 4.07f, 0f, false, false, 0.57f, -2.06f)
                verticalLineTo(36f)
                horizontalLineToRelative(40f)
                verticalLineTo(99.14f)
                arcToRelative(4.07f, 4.07f, 0f, false, false, 0.57f, 2.06f)
                lineToRelative(41f, 68.33f)
                curveToRelative(-12.76f, 3.94f, -32.54f, 4.68f, -59.75f, -9.1f)
                curveToRelative(-18f, -9.14f, -35f, -13.24f, -50.54f, -12.29f)
                close()
                moveTo(211.46f, 210f)
                arcToRelative(3.94f, 3.94f, 0f, false, true, -3.48f, 2f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -3.43f, -6.06f)
                lineToRelative(29.53f, -49.21f)
                curveToRelative(15.54f, -2.43f, 33.05f, 1.21f, 52.07f, 10.84f)
                curveTo(144.54f, 176.86f, 160f, 180f, 172.42f, 180f)
                arcToRelative(65f, 65f, 0f, false, false, 21.36f, -3.46f)
                lineToRelative(17.63f, 29.38f)
                arcTo(3.92f, 3.92f, 0f, false, true, 211.46f, 210f)
                close()
            }
        }.build()
        return _Flask!!
    }

@Suppress("ObjectPropertyName")
private var _Flask: ImageVector? = null
