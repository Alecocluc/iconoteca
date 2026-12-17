package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.AndroidLogo: ImageVector
    get() {
        if (_AndroidLogo != null) {
            return _AndroidLogo!!
        }
        _AndroidLogo = ImageVector.Builder(
            name = "AndroidLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(207.06f, 88.67f)
                curveToRelative(-0.74f, -0.74f, -1.49f, -1.46f, -2.24f, -2.17f)
                lineToRelative(24.84f, -24.84f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -11.32f)
                lineToRelative(-26f, 26f)
                arcToRelative(111.43f, 111.43f, 0f, false, false, -128.55f, 0.19f)
                lineTo(37.66f, 50.34f)
                arcTo(8f, 8f, 0f, false, false, 26.34f, 61.66f)
                lineTo(51.4f, 86.72f)
                arcTo(113.38f, 113.38f, 0f, false, false, 16f, 169.13f)
                verticalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(224f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(168f)
                arcTo(111.25f, 111.25f, 0f, false, false, 207.06f, 88.67f)
                close()
                moveTo(92f, 168f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 92f, 168f)
                close()
                moveToRelative(72f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 164f, 168f)
                close()
            }
        }.build()
        return _AndroidLogo!!
    }

@Suppress("ObjectPropertyName")
private var _AndroidLogo: ImageVector? = null
