package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.MicrosoftWordLogo: ImageVector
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
                moveTo(200f, 26f)
                horizontalLineTo(72f)
                arcTo(14f, 14f, 0f, false, false, 58f, 40f)
                verticalLineTo(66f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(58f)
                verticalLineToRelative(26f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 200f, 26f)
                close()
                moveToRelative(-42f, 76f)
                horizontalLineToRelative(44f)
                verticalLineToRelative(52f)
                horizontalLineTo(158f)
                close()
                moveTo(70f, 40f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(200f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(90f)
                horizontalLineTo(158f)
                verticalLineTo(80f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(70f)
                close()
                moveTo(38f, 176f)
                verticalLineTo(80f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(144f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(96f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(40f)
                arcTo(2f, 2f, 0f, false, true, 38f, 176f)
                close()
                moveToRelative(162f, 42f)
                horizontalLineTo(72f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(190f)
                horizontalLineToRelative(74f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(166f)
                horizontalLineToRelative(44f)
                verticalLineToRelative(50f)
                arcTo(2f, 2f, 0f, false, true, 200f, 218f)
                close()
                moveTo(70.18f, 153.46f)
                lineToRelative(-12f, -48f)
                arcToRelative(6f, 6f, 0f, true, true, 11.64f, -2.92f)
                lineToRelative(8.07f, 32.27f)
                lineToRelative(8.74f, -17.49f)
                arcToRelative(6f, 6f, 0f, false, true, 10.74f, 0f)
                lineToRelative(8.74f, 17.49f)
                lineToRelative(8.07f, -32.27f)
                arcToRelative(6f, 6f, 0f, true, true, 11.64f, 2.92f)
                lineToRelative(-12f, 48f)
                arcToRelative(6f, 6f, 0f, false, true, -5.17f, 4.5f)
                arcToRelative(4.63f, 4.63f, 0f, false, true, -0.65f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, -5.37f, -3.32f)
                lineTo(92f, 133.42f)
                lineTo(81.37f, 154.68f)
                arcToRelative(6f, 6f, 0f, false, true, -11.19f, -1.22f)
                close()
            }
        }.build()
        return _MicrosoftWordLogo!!
    }

@Suppress("ObjectPropertyName")
private var _MicrosoftWordLogo: ImageVector? = null
