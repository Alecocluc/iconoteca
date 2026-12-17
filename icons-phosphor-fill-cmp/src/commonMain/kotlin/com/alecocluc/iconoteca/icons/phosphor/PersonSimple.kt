package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.PersonSimple: ImageVector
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
                moveTo(95.89f, 48f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, 32f)
                arcTo(32f, 32f, 0f, false, true, 95.89f, 48f)
                close()
                moveToRelative(132.23f, 73.14f)
                curveTo(226.4f, 120.11f, 185.55f, 96f, 128f, 96f)
                reflectiveCurveTo(29.6f, 120.11f, 27.88f, 121.14f)
                arcToRelative(8f, 8f, 0f, false, false, 8.24f, 13.72f)
                curveToRelative(0.36f, -0.22f, 34.91f, -20.6f, 83.88f, -22.68f)
                verticalLineTo(149f)
                lineTo(58f, 218.69f)
                arcToRelative(8f, 8f, 0f, true, false, 12f, 10.62f)
                lineTo(128f, 164f)
                lineToRelative(58f, 65.27f)
                arcToRelative(8f, 8f, 0f, false, false, 12f, -10.62f)
                lineTo(136f, 149f)
                verticalLineTo(112.19f)
                curveToRelative(48.77f, 2.08f, 83.53f, 22.46f, 83.88f, 22.67f)
                arcToRelative(8f, 8f, 0f, true, false, 8.24f, -13.72f)
                close()
            }
        }.build()
        return _PersonSimple!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSimple: ImageVector? = null
