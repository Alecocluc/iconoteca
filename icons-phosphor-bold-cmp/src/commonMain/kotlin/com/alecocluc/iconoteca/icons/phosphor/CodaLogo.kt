package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CodaLogo: ImageVector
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
                moveTo(176f, 92f)
                arcToRelative(35.79f, 35.79f, 0f, false, true, 19.38f, 5.47f)
                arcTo(16f, 16f, 0f, false, false, 220f, 84f)
                verticalLineTo(48f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 36f, 48f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(172f)
                arcToRelative(16f, 16f, 0f, false, false, -24.6f, -13.48f)
                curveToRelative(-6.58f, 4.22f, -11.89f, 5.76f, -18.92f, 5.48f)
                horizontalLineTo(176f)
                arcToRelative(36f, 36f, 0f, false, true, 0f, -72f)
                close()
                moveToRelative(-0.24f, 96f)
                arcTo(52.4f, 52.4f, 0f, false, false, 196f, 185f)
                verticalLineToRelative(19f)
                horizontalLineTo(60f)
                verticalLineTo(52f)
                horizontalLineTo(196f)
                verticalLineTo(71.3f)
                arcTo(61.55f, 61.55f, 0f, false, false, 176f, 68f)
                arcToRelative(60f, 60f, 0f, false, false, -0.24f, 120f)
                close()
            }
        }.build()
        return _CodaLogo!!
    }

@Suppress("ObjectPropertyName")
private var _CodaLogo: ImageVector? = null
