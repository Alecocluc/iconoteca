package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Balloon: ImageVector
    get() {
        if (_Balloon != null) {
            return _Balloon!!
        }
        _Balloon = ImageVector.Builder(
            name = "Balloon",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 20f)
                arcToRelative(84.09f, 84.09f, 0f, false, false, -84f, 84f)
                curveToRelative(0f, 22.57f, 9.08f, 47.63f, 24.28f, 67f)
                curveToRelative(12.68f, 16.17f, 28f, 26.81f, 44.22f, 31f)
                lineToRelative(-12.18f, 28.4f)
                arcTo(4f, 4f, 0f, false, false, 104f, 236f)
                horizontalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, false, 3.68f, -5.58f)
                lineTo(143.5f, 202f)
                curveToRelative(16.23f, -4.17f, 31.54f, -14.81f, 44.22f, -31f)
                curveToRelative(15.2f, -19.41f, 24.28f, -44.47f, 24.28f, -67f)
                arcTo(84.09f, 84.09f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(17.93f, 208f)
                horizontalLineTo(110.07f)
                lineToRelative(10.48f, -24.46f)
                arcToRelative(60.56f, 60.56f, 0f, false, false, 14.9f, 0f)
                close()
                moveTo(128f, 196f)
                curveToRelative(-42.1f, 0f, -76f, -50.33f, -76f, -92f)
                arcToRelative(76f, 76f, 0f, false, true, 152f, 0f)
                curveTo(204f, 145.67f, 170.1f, 196f, 128f, 196f)
                close()
                moveTo(180f, 95.34f)
                arcToRelative(4f, 4f, 0f, false, true, -3.29f, 4.61f)
                arcToRelative(5f, 5f, 0f, false, true, -0.66f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -3.95f, -3.34f)
                arcTo(45.31f, 45.31f, 0f, false, false, 135.34f, 60f)
                arcToRelative(4f, 4f, 0f, false, true, 1.32f, -7.9f)
                arcTo(53.46f, 53.46f, 0f, false, true, 180f, 95.34f)
                close()
            }
        }.build()
        return _Balloon!!
    }

@Suppress("ObjectPropertyName")
private var _Balloon: ImageVector? = null
