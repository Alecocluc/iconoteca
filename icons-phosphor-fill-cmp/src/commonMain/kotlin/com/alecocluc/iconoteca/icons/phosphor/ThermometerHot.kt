package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ThermometerHot: ImageVector
    get() {
        if (_ThermometerHot != null) {
            return _ThermometerHot!!
        }
        _ThermometerHot = ImageVector.Builder(
            name = "ThermometerHot",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(177.41f, 80.54f)
                arcToRelative(8f, 8f, 0f, false, true, 2.05f, -11.12f)
                curveToRelative(10.4f, -7.18f, 26.68f, -7.18f, 37.08f, 0f)
                curveToRelative(5f, 3.47f, 13.88f, 3.47f, 18.92f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, 9.08f, 13.16f)
                arcToRelative(34.64f, 34.64f, 0f, false, true, -37.08f, 0f)
                curveToRelative(-5f, -3.47f, -13.88f, -3.47f, -18.92f, 0f)
                arcTo(8f, 8f, 0f, false, true, 177.41f, 80.54f)
                close()
                moveToRelative(58.05f, 20.88f)
                curveToRelative(-5f, 3.47f, -13.88f, 3.47f, -18.92f, 0f)
                curveToRelative(-10.4f, -7.18f, -26.68f, -7.18f, -37.08f, 0f)
                arcToRelative(8f, 8f, 0f, true, false, 9.08f, 13.16f)
                curveToRelative(5f, -3.47f, 13.88f, -3.47f, 18.92f, 0f)
                arcToRelative(34.64f, 34.64f, 0f, false, false, 37.08f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, -9.08f, -13.16f)
                close()
                moveTo(176f, 192f)
                arcToRelative(56f, 56f, 0f, true, true, -88f, -45.92f)
                verticalLineTo(40f)
                arcToRelative(32f, 32f, 0f, false, true, 64f, 0f)
                verticalLineTo(146.08f)
                arcTo(56f, 56f, 0f, false, true, 176f, 192f)
                close()
                moveTo(136f, 40f)
                arcToRelative(16f, 16f, 0f, false, false, -32f, 0f)
                verticalLineTo(80f)
                horizontalLineToRelative(32f)
                close()
            }
        }.build()
        return _ThermometerHot!!
    }

@Suppress("ObjectPropertyName")
private var _ThermometerHot: ImageVector? = null
