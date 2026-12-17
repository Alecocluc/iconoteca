package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.AppStoreLogo: ImageVector
    get() {
        if (_AppStoreLogo != null) {
            return _AppStoreLogo!!
        }
        _AppStoreLogo = ImageVector.Builder(
            name = "AppStoreLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(60.9f, 194f)
                lineToRelative(-9.46f, 16f)
                arcTo(4f, 4f, 0f, true, true, 44.56f, 206f)
                lineTo(54f, 190f)
                arcTo(4f, 4f, 0f, false, true, 60.9f, 194f)
                close()
                moveTo(232f, 156f)
                horizontalLineTo(181.92f)
                lineTo(150f, 102f)
                arcToRelative(4f, 4f, 0f, true, false, -6.89f, 4.07f)
                lineTo(204.56f, 210f)
                arcToRelative(4f, 4f, 0f, true, false, 6.88f, -4.07f)
                lineToRelative(-24.79f, -42f)
                horizontalLineTo(232f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(-89.53f, 0f)
                horizontalLineTo(83.37f)
                lineTo(155.44f, 34f)
                arcTo(4f, 4f, 0f, true, false, 148.56f, 30f)
                lineTo(128f, 64.75f)
                lineTo(107.44f, 30f)
                arcTo(4f, 4f, 0f, true, false, 100.56f, 34f)
                lineToRelative(22.79f, 38.58f)
                lineTo(74.08f, 156f)
                horizontalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(142.47f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, -8f)
                close()
            }
        }.build()
        return _AppStoreLogo!!
    }

@Suppress("ObjectPropertyName")
private var _AppStoreLogo: ImageVector? = null
