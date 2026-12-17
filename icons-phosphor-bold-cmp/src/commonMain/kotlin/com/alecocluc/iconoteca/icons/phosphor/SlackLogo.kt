package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SlackLogo: ImageVector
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
                moveTo(236f, 104f)
                arcToRelative(36f, 36f, 0f, false, false, -48f, -33.94f)
                verticalLineTo(56f)
                arcToRelative(36f, 36f, 0f, false, false, -60f, -26.8f)
                arcTo(36f, 36f, 0f, false, false, 70.06f, 68f)
                horizontalLineTo(56f)
                arcToRelative(36f, 36f, 0f, false, false, -26.8f, 60f)
                arcTo(36f, 36f, 0f, false, false, 68f, 185.94f)
                verticalLineTo(200f)
                arcToRelative(36f, 36f, 0f, false, false, 60f, 26.8f)
                arcTo(36f, 36f, 0f, false, false, 185.94f, 188f)
                horizontalLineTo(200f)
                arcToRelative(36f, 36f, 0f, false, false, 26.8f, -60f)
                arcTo(35.82f, 35.82f, 0f, false, false, 236f, 104f)
                close()
                moveTo(200f, 92f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(188f)
                verticalLineTo(104f)
                arcTo(12f, 12f, 0f, false, true, 200f, 92f)
                close()
                moveTo(152f, 44f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(140f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, true, 152f, 44f)
                close()
                moveTo(92f, 56f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineTo(68f)
                horizontalLineTo(104f)
                arcTo(12f, 12f, 0f, false, true, 92f, 56f)
                close()
                moveTo(56f, 92f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineToRelative(12f)
                horizontalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                close()
                moveToRelative(0f, 72f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(68f)
                verticalLineToRelative(12f)
                arcTo(12f, 12f, 0f, false, true, 56f, 164f)
                close()
                moveToRelative(48f, 48f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(60f)
                arcTo(12f, 12f, 0f, false, true, 104f, 212f)
                close()
                moveToRelative(60f, -12f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(188f)
                horizontalLineToRelative(12f)
                arcTo(12f, 12f, 0f, false, true, 164f, 200f)
                close()
                moveToRelative(36f, -36f)
                horizontalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(140f)
                horizontalLineToRelative(60f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                close()
            }
        }.build()
        return _SlackLogo!!
    }

@Suppress("ObjectPropertyName")
private var _SlackLogo: ImageVector? = null
