package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.MicrosoftWordLogo: ImageVector
    get() {
        if (_MicrosoftWordLogo != null) {
            return _MicrosoftWordLogo!!
        }
        _MicrosoftWordLogo = ImageVector.Builder(
            name = "MicrosoftWordLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 20f)
                horizontalLineTo(72f)
                arcTo(20f, 20f, 0f, false, false, 52f, 40f)
                verticalLineTo(56f)
                horizontalLineTo(36f)
                arcTo(20f, 20f, 0f, false, false, 16f, 76f)
                verticalLineTo(180f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(52f)
                verticalLineToRelative(16f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 200f, 20f)
                close()
                moveToRelative(-32f, 88f)
                horizontalLineToRelative(28f)
                verticalLineToRelative(40f)
                horizontalLineTo(168f)
                close()
                moveTo(76f, 44f)
                horizontalLineTo(196f)
                verticalLineTo(84f)
                horizontalLineTo(168f)
                verticalLineTo(76f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(76f)
                close()
                moveTo(40f, 80f)
                horizontalLineTo(144f)
                verticalLineToRelative(96f)
                horizontalLineTo(40f)
                close()
                moveTo(76f, 212f)
                verticalLineTo(200f)
                horizontalLineToRelative(72f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(28f)
                verticalLineToRelative(40f)
                close()
                moveTo(64.36f, 154.91f)
                lineToRelative(-12f, -48f)
                arcToRelative(12f, 12f, 0f, true, true, 23.28f, -5.82f)
                lineToRelative(4.13f, 16.53f)
                lineToRelative(1.5f, -3f)
                arcToRelative(12f, 12f, 0f, false, true, 21.46f, 0f)
                lineToRelative(1.5f, 3f)
                lineToRelative(4.13f, -16.53f)
                arcToRelative(12f, 12f, 0f, false, true, 23.28f, 5.82f)
                lineToRelative(-12f, 48f)
                arcToRelative(12f, 12f, 0f, false, true, -10.33f, 9f)
                arcTo(11.62f, 11.62f, 0f, false, true, 108f, 164f)
                arcToRelative(12f, 12f, 0f, false, true, -10.73f, -6.63f)
                lineTo(92f, 146.83f)
                lineToRelative(-5.27f, 10.54f)
                arcToRelative(12f, 12f, 0f, false, true, -22.37f, -2.46f)
                close()
            }
        }.build()
        return _MicrosoftWordLogo!!
    }

@Suppress("ObjectPropertyName")
private var _MicrosoftWordLogo: ImageVector? = null
