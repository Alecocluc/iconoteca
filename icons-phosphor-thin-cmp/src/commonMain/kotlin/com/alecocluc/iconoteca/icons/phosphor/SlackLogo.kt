package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SlackLogo: ImageVector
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
                moveTo(214.4f, 128f)
                arcTo(28f, 28f, 0f, true, false, 180f, 84.43f)
                verticalLineTo(56f)
                arcToRelative(28f, 28f, 0f, false, false, -52f, -14.4f)
                arcTo(28f, 28f, 0f, true, false, 84.43f, 76f)
                horizontalLineTo(56f)
                arcToRelative(28f, 28f, 0f, false, false, -14.4f, 52f)
                arcTo(28f, 28f, 0f, true, false, 76f, 171.57f)
                verticalLineTo(200f)
                arcToRelative(28f, 28f, 0f, false, false, 52f, 14.41f)
                arcTo(28f, 28f, 0f, true, false, 171.57f, 180f)
                horizontalLineTo(200f)
                arcToRelative(28f, 28f, 0f, false, false, 14.4f, -52f)
                close()
                moveTo(76f, 152f)
                arcToRelative(20f, 20f, 0f, true, true, -20f, -20f)
                horizontalLineTo(76f)
                close()
                moveToRelative(48f, 48f)
                arcToRelative(20f, 20f, 0f, false, true, -40f, 0f)
                verticalLineTo(152f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, -20f)
                horizontalLineToRelative(20f)
                close()
                moveToRelative(0f, -76f)
                horizontalLineTo(56f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, -40f)
                horizontalLineToRelative(48f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                close()
                moveToRelative(0f, -48f)
                horizontalLineTo(104f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                close()
                moveToRelative(56f, 28f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, 20f)
                horizontalLineTo(180f)
                close()
                moveTo(132f, 56f)
                arcToRelative(20f, 20f, 0f, false, true, 40f, 0f)
                verticalLineToRelative(48f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(132f)
                close()
                moveToRelative(40f, 144f)
                arcToRelative(20f, 20f, 0f, false, true, -40f, 0f)
                verticalLineTo(180f)
                horizontalLineToRelative(20f)
                arcTo(20f, 20f, 0f, false, true, 172f, 200f)
                close()
                moveToRelative(28f, -28f)
                horizontalLineTo(152f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(132f)
                horizontalLineToRelative(68f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, 40f)
                close()
            }
        }.build()
        return _SlackLogo!!
    }

@Suppress("ObjectPropertyName")
private var _SlackLogo: ImageVector? = null
