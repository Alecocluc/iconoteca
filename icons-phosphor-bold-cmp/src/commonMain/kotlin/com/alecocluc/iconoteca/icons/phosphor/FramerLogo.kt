package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FramerLogo: ImageVector
    get() {
        if (_FramerLogo != null) {
            return _FramerLogo!!
        }
        _FramerLogo = ImageVector.Builder(
            name = "FramerLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212f, 96f)
                verticalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, false, -8f, 21f)
                lineTo(96.44f, 84f)
                horizontalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 44f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 3.52f, 8.49f)
                lineToRelative(72f, 72f)
                arcTo(12f, 12f, 0f, false, false, 140f, 232f)
                verticalLineTo(172f)
                horizontalLineToRelative(60f)
                arcToRelative(12f, 12f, 0f, false, false, 8f, -21f)
                lineToRelative(-48.41f, -43f)
                horizontalLineTo(200f)
                arcTo(12f, 12f, 0f, false, false, 212f, 96f)
                close()
                moveToRelative(-43.56f, 52f)
                horizontalLineTo(128f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(43f)
                lineTo(68f, 155f)
                verticalLineTo(108f)
                horizontalLineToRelative(55.44f)
                close()
                moveTo(188f, 84f)
                horizontalLineTo(132.56f)
                lineToRelative(-45f, -40f)
                horizontalLineTo(188f)
                close()
            }
        }.build()
        return _FramerLogo!!
    }

@Suppress("ObjectPropertyName")
private var _FramerLogo: ImageVector? = null
