package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.TwitchLogo: ImageVector
    get() {
        if (_TwitchLogo != null) {
            return _TwitchLogo!!
        }
        _TwitchLogo = ImageVector.Builder(
            name = "TwitchLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 48f)
                verticalLineTo(156.25f)
                arcToRelative(8f, 8f, 0f, false, true, -2.88f, 6.15f)
                lineToRelative(-42.89f, 35.75f)
                arcTo(8.05f, 8.05f, 0f, false, true, 165.1f, 200f)
                horizontalLineTo(122.9f)
                arcToRelative(8.05f, 8.05f, 0f, false, false, -5.13f, 1.85f)
                lineTo(72f, 240f)
                verticalLineTo(200f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(208f)
                arcTo(8f, 8f, 0f, false, true, 216f, 48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 32f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 48f)
                verticalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(64f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 13.12f, 6.15f)
                lineTo(122.9f, 208f)
                horizontalLineToRelative(42.2f)
                arcToRelative(16f, 16f, 0f, false, false, 10.25f, -3.71f)
                lineToRelative(42.89f, -35.75f)
                arcTo(15.93f, 15.93f, 0f, false, false, 224f, 156.25f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 208f, 32f)
                close()
                moveToRelative(0f, 124.25f)
                lineTo(165.1f, 192f)
                horizontalLineTo(122.9f)
                arcToRelative(16f, 16f, 0f, false, false, -10.25f, 3.71f)
                lineTo(80f, 222.92f)
                verticalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(48f)
                verticalLineTo(48f)
                horizontalLineTo(208f)
                close()
                moveTo(160f, 136f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(-48f, 0f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
            }
        }.build()
        return _TwitchLogo!!
    }

@Suppress("ObjectPropertyName")
private var _TwitchLogo: ImageVector? = null
