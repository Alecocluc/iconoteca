package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CodaLogo: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 128f)
                arcToRelative(48f, 48f, 0f, false, false, 48f, 48f)
                curveToRelative(10.27f, 0.41f, 17.9f, -2.25f, 25.88f, -7.37f)
                arcTo(4f, 4f, 0f, false, true, 208f, 172f)
                verticalLineToRelative(36f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineTo(84f)
                arcToRelative(4f, 4f, 0f, false, true, -6.15f, 3.36f)
                arcTo(48.24f, 48.24f, 0f, false, false, 128f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(176f, 88f)
                arcToRelative(39.79f, 39.79f, 0f, false, true, 21.53f, 6.1f)
                arcTo(12f, 12f, 0f, false, false, 216f, 84f)
                verticalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(172f)
                arcToRelative(12f, 12f, 0f, false, false, -18.44f, -10.11f)
                curveToRelative(-7.25f, 4.65f, -13.41f, 6.41f, -21.24f, 6.11f)
                horizontalLineTo(176f)
                arcToRelative(40f, 40f, 0f, false, true, 0f, -80f)
                close()
                moveToRelative(-56f, 40f)
                arcToRelative(56.07f, 56.07f, 0f, false, false, 55.84f, 56f)
                arcTo(48.4f, 48.4f, 0f, false, false, 200f, 178.89f)
                verticalLineTo(208f)
                horizontalLineTo(56f)
                verticalLineTo(48f)
                horizontalLineTo(200f)
                verticalLineTo(77.23f)
                arcTo(56.3f, 56.3f, 0f, false, false, 120f, 128f)
                close()
            }
        }.build()
        return _CodaLogo!!
    }

@Suppress("ObjectPropertyName")
private var _CodaLogo: ImageVector? = null
