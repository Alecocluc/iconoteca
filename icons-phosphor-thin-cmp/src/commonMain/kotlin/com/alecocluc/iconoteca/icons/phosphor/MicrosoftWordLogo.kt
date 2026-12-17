package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.MicrosoftWordLogo: ImageVector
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
                moveTo(200f, 28f)
                horizontalLineTo(72f)
                arcTo(12f, 12f, 0f, false, false, 60f, 40f)
                verticalLineTo(68f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(60f)
                verticalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 200f, 28f)
                close()
                moveToRelative(-44f, 72f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(56f)
                horizontalLineTo(156f)
                close()
                moveTo(68f, 40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(92f)
                horizontalLineTo(156f)
                verticalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(68f)
                close()
                moveTo(36f, 176f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(144f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(40f)
                arcTo(4f, 4f, 0f, false, true, 36f, 176f)
                close()
                moveToRelative(164f, 44f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(188f)
                horizontalLineToRelative(76f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(164f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(52f)
                arcTo(4f, 4f, 0f, false, true, 200f, 220f)
                close()
                moveTo(72.12f, 153f)
                lineToRelative(-12f, -48f)
                arcTo(4f, 4f, 0f, true, true, 67.88f, 103f)
                lineToRelative(9.38f, 37.51f)
                lineToRelative(11.16f, -22.33f)
                arcToRelative(4f, 4f, 0f, false, true, 7.16f, 0f)
                lineToRelative(11.16f, 22.33f)
                lineTo(116.12f, 103f)
                arcToRelative(4f, 4f, 0f, false, true, 7.76f, 1.94f)
                lineToRelative(-12f, 48f)
                arcToRelative(4f, 4f, 0f, false, true, -3.44f, 3f)
                lineToRelative(-0.44f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -3.58f, -2.21f)
                lineTo(92f, 128.94f)
                lineTo(79.58f, 153.79f)
                arcToRelative(4f, 4f, 0f, false, true, -7.46f, -0.82f)
                close()
            }
        }.build()
        return _MicrosoftWordLogo!!
    }

@Suppress("ObjectPropertyName")
private var _MicrosoftWordLogo: ImageVector? = null
