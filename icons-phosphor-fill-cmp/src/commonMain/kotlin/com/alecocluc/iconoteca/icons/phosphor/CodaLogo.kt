package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CodaLogo: ImageVector
    get() {
        if (_CodaLogo != null) {
            return _CodaLogo!!
        }
        _CodaLogo = ImageVector.Builder(
            name = "CodaLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(136f, 128f)
                arcToRelative(40f, 40f, 0f, false, false, 40f, 40f)
                horizontalLineToRelative(0.32f)
                curveToRelative(7.83f, 0.3f, 14f, -1.46f, 21.24f, -6.11f)
                arcTo(12f, 12f, 0f, false, true, 216f, 172f)
                verticalLineToRelative(36f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(56f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, true, 56f, 32f)
                horizontalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineTo(84f)
                arcToRelative(12f, 12f, 0f, false, true, -18.47f, 10.1f)
                arcTo(40.23f, 40.23f, 0f, false, false, 136f, 128f)
                close()
            }
        }.build()
        return _CodaLogo!!
    }

@Suppress("ObjectPropertyName")
private var _CodaLogo: ImageVector? = null
