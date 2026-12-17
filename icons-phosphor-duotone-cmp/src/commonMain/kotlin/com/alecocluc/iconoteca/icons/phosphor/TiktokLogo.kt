package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.TiktokLogo: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 120f)
                arcToRelative(95.55f, 95.55f, 0f, false, true, -56f, -18f)
                verticalLineToRelative(54f)
                arcToRelative(68f, 68f, 0f, false, true, -136f, 0f)
                curveToRelative(0f, -33.46f, 24.17f, -62.33f, 56f, -68f)
                verticalLineToRelative(42.69f)
                arcTo(28f, 28f, 0f, true, false, 128f, 156f)
                verticalLineTo(24f)
                horizontalLineToRelative(40f)
                arcToRelative(56f, 56f, 0f, false, false, 56f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 72f)
                arcToRelative(48.05f, 48.05f, 0f, false, true, -48f, -48f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(128f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(156f)
                arcToRelative(20f, 20f, 0f, true, true, -28.57f, -18.08f)
                arcTo(8f, 8f, 0f, false, false, 96f, 130.69f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, -9.4f, -7.88f)
                curveTo(50.91f, 86.48f, 24f, 119.1f, 24f, 156f)
                arcToRelative(76f, 76f, 0f, false, false, 152f, 0f)
                verticalLineTo(116.29f)
                arcTo(103.25f, 103.25f, 0f, false, false, 224f, 128f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(80f)
                arcTo(8f, 8f, 0f, false, false, 224f, 72f)
                close()
                moveToRelative(-8f, 39.64f)
                arcToRelative(87.19f, 87.19f, 0f, false, true, -43.33f, -16.15f)
                arcTo(8f, 8f, 0f, false, false, 160f, 102f)
                verticalLineToRelative(54f)
                arcToRelative(60f, 60f, 0f, false, true, -120f, 0f)
                curveToRelative(0f, -25.9f, 16.64f, -49.13f, 40f, -57.6f)
                verticalLineToRelative(27.67f)
                arcTo(36f, 36f, 0f, true, false, 136f, 156f)
                verticalLineTo(32f)
                horizontalLineToRelative(24.5f)
                arcTo(64.14f, 64.14f, 0f, false, false, 216f, 87.5f)
                close()
            }
        }.build()
        return _TiktokLogo!!
    }

@Suppress("ObjectPropertyName")
private var _TiktokLogo: ImageVector? = null
