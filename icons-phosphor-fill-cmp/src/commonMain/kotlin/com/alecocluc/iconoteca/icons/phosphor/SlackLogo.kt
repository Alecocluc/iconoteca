package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.SlackLogo: ImageVector
    get() {
        if (_SlackLogo != null) {
            return _SlackLogo!!
        }
        _SlackLogo = ImageVector.Builder(
            name = "SlackLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(221.13f, 128f)
                arcTo(32f, 32f, 0f, false, false, 184f, 76.31f)
                verticalLineTo(56f)
                arcToRelative(32f, 32f, 0f, false, false, -56f, -21.13f)
                arcTo(32f, 32f, 0f, false, false, 76.31f, 72f)
                horizontalLineTo(56f)
                arcToRelative(32f, 32f, 0f, false, false, -21.13f, 56f)
                arcTo(32f, 32f, 0f, false, false, 72f, 179.69f)
                verticalLineTo(200f)
                arcToRelative(32f, 32f, 0f, false, false, 56f, 21.13f)
                arcTo(32f, 32f, 0f, false, false, 179.69f, 184f)
                horizontalLineTo(200f)
                arcToRelative(32f, 32f, 0f, false, false, 21.13f, -56f)
                close()
                moveTo(88f, 56f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                verticalLineTo(72f)
                horizontalLineTo(104f)
                arcTo(16f, 16f, 0f, false, true, 88f, 56f)
                close()
                moveTo(40f, 104f)
                arcTo(16f, 16f, 0f, false, true, 56f, 88f)
                horizontalLineToRelative(48f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineToRelative(16f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, true, 40f, 104f)
                close()
                moveToRelative(128f, 96f)
                arcToRelative(16f, 16f, 0f, false, true, -32f, 0f)
                verticalLineTo(184f)
                horizontalLineToRelative(16f)
                arcTo(16f, 16f, 0f, false, true, 168f, 200f)
                close()
                moveToRelative(32f, -32f)
                horizontalLineTo(152f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(136f)
                horizontalLineToRelative(64f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, 32f)
                close()
            }
        }.build()
        return _SlackLogo!!
    }

@Suppress("ObjectPropertyName")
private var _SlackLogo: ImageVector? = null
