package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.TiktokLogo: ImageVector
    get() {
        if (_TiktokLogo != null) {
            return _TiktokLogo!!
        }
        _TiktokLogo = ImageVector.Builder(
            name = "TiktokLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 80f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                arcToRelative(103.25f, 103.25f, 0f, false, true, -48f, -11.71f)
                verticalLineTo(156f)
                arcToRelative(76f, 76f, 0f, false, true, -152f, 0f)
                curveToRelative(0f, -36.9f, 26.91f, -69.52f, 62.6f, -75.88f)
                arcTo(8f, 8f, 0f, false, true, 96f, 88f)
                verticalLineToRelative(42.69f)
                arcToRelative(8f, 8f, 0f, false, true, -4.57f, 7.23f)
                arcTo(20f, 20f, 0f, true, false, 120f, 156f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                arcToRelative(48.05f, 48.05f, 0f, false, false, 48f, 48f)
                arcTo(8f, 8f, 0f, false, true, 232f, 80f)
                close()
            }
        }.build()
        return _TiktokLogo!!
    }

@Suppress("ObjectPropertyName")
private var _TiktokLogo: ImageVector? = null
