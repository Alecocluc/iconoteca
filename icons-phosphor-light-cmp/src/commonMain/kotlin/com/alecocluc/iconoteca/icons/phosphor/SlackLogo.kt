package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SlackLogo: ImageVector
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
                moveTo(218f, 128f)
                arcToRelative(30f, 30f, 0f, true, false, -36f, -48f)
                verticalLineTo(56f)
                arcToRelative(30f, 30f, 0f, false, false, -54f, -18f)
                arcTo(30f, 30f, 0f, true, false, 80f, 74f)
                horizontalLineTo(56f)
                arcToRelative(30f, 30f, 0f, false, false, -18f, 54f)
                arcToRelative(30f, 30f, 0f, true, false, 36f, 48f)
                verticalLineToRelative(24f)
                arcToRelative(30f, 30f, 0f, false, false, 54f, 18f)
                arcToRelative(30f, 30f, 0f, true, false, 48f, -36f)
                horizontalLineToRelative(24f)
                arcToRelative(30f, 30f, 0f, false, false, 18f, -54f)
                close()
                moveTo(200f, 86f)
                arcToRelative(18f, 18f, 0f, false, true, 0f, 36f)
                horizontalLineTo(182f)
                verticalLineTo(104f)
                arcTo(18f, 18f, 0f, false, true, 200f, 86f)
                close()
                moveTo(152f, 38f)
                arcToRelative(18f, 18f, 0f, false, true, 18f, 18f)
                verticalLineToRelative(48f)
                arcToRelative(18f, 18f, 0f, false, true, -18f, 18f)
                horizontalLineTo(134f)
                verticalLineTo(56f)
                arcTo(18f, 18f, 0f, false, true, 152f, 38f)
                close()
                moveTo(86f, 56f)
                arcToRelative(18f, 18f, 0f, false, true, 36f, 0f)
                verticalLineTo(74f)
                horizontalLineTo(104f)
                arcTo(18f, 18f, 0f, false, true, 86f, 56f)
                close()
                moveTo(38f, 104f)
                arcTo(18f, 18f, 0f, false, true, 56f, 86f)
                horizontalLineToRelative(48f)
                arcToRelative(18f, 18f, 0f, false, true, 18f, 18f)
                verticalLineToRelative(18f)
                horizontalLineTo(56f)
                arcTo(18f, 18f, 0f, false, true, 38f, 104f)
                close()
                moveToRelative(18f, 66f)
                arcToRelative(18f, 18f, 0f, false, true, 0f, -36f)
                horizontalLineTo(74f)
                verticalLineToRelative(18f)
                arcTo(18f, 18f, 0f, false, true, 56f, 170f)
                close()
                moveToRelative(48f, 48f)
                arcToRelative(18f, 18f, 0f, false, true, -18f, -18f)
                verticalLineTo(152f)
                arcToRelative(18f, 18f, 0f, false, true, 18f, -18f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(66f)
                arcTo(18f, 18f, 0f, false, true, 104f, 218f)
                close()
                moveToRelative(66f, -18f)
                arcToRelative(18f, 18f, 0f, false, true, -36f, 0f)
                verticalLineTo(182f)
                horizontalLineToRelative(18f)
                arcTo(18f, 18f, 0f, false, true, 170f, 200f)
                close()
                moveToRelative(30f, -30f)
                horizontalLineTo(152f)
                arcToRelative(18f, 18f, 0f, false, true, -18f, -18f)
                verticalLineTo(134f)
                horizontalLineToRelative(66f)
                arcToRelative(18f, 18f, 0f, false, true, 0f, 36f)
                close()
            }
        }.build()
        return _SlackLogo!!
    }

@Suppress("ObjectPropertyName")
private var _SlackLogo: ImageVector? = null
