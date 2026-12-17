package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FlagBanner: ImageVector
    get() {
        if (_FlagBanner != null) {
            return _FlagBanner!!
        }
        _FlagBanner = ImageVector.Builder(
            name = "FlagBanner",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 56f)
                lineToRelative(-45.71f, 96f)
                horizontalLineTo(32f)
                lineToRelative(48f, -52f)
                lineTo(32f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230.76f, 51.73f)
                arcTo(8f, 8f, 0f, false, false, 224f, 48f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, -5.41f, 13.9f)
                lineToRelative(42.09f, 38.57f)
                lineToRelative(-42.56f, 46.1f)
                arcTo(8f, 8f, 0f, false, false, 32f, 160f)
                horizontalLineTo(165.62f)
                lineToRelative(-28.84f, 60.56f)
                arcToRelative(8f, 8f, 0f, true, false, 14.44f, 6.88f)
                lineToRelative(80f, -168f)
                arcTo(8f, 8f, 0f, false, false, 230.76f, 51.73f)
                close()
                moveTo(173.23f, 144f)
                horizontalLineToRelative(-123f)
                lineToRelative(35.61f, -38.57f)
                arcToRelative(8f, 8f, 0f, false, false, -0.47f, -11.33f)
                lineTo(52.57f, 64f)
                horizontalLineTo(211.33f)
                close()
            }
        }.build()
        return _FlagBanner!!
    }

@Suppress("ObjectPropertyName")
private var _FlagBanner: ImageVector? = null
