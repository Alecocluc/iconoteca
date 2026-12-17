package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.SlackLogo: ImageVector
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
                moveTo(72f, 152f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                horizontalLineTo(72f)
                close()
                moveToRelative(48f, 48f)
                arcToRelative(16f, 16f, 0f, false, true, -32f, 0f)
                verticalLineTo(152f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, -16f)
                horizontalLineToRelative(16f)
                close()
                moveToRelative(0f, -80f)
                horizontalLineTo(56f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, -32f)
                horizontalLineToRelative(48f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                close()
                moveToRelative(0f, -48f)
                horizontalLineTo(104f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                close()
                moveToRelative(16f, -16f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                verticalLineToRelative(48f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(136f)
                close()
                moveToRelative(16f, 160f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(184f)
                horizontalLineToRelative(16f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, 32f)
                close()
                moveToRelative(48f, -48f)
                horizontalLineTo(152f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(136f)
                horizontalLineToRelative(64f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, 32f)
                close()
                moveToRelative(0f, -48f)
                horizontalLineTo(184f)
                verticalLineTo(104f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, 16f)
                close()
            }
        }.build()
        return _SlackLogo!!
    }

@Suppress("ObjectPropertyName")
private var _SlackLogo: ImageVector? = null
