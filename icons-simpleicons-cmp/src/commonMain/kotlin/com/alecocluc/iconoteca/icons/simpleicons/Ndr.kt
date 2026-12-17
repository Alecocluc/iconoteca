package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Ndr: ImageVector
    get() {
        if (_Ndr != null) {
            return _Ndr!!
        }
        _Ndr = ImageVector.Builder(
            name = "Ndr",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.184f, 19.325f)
                lineToRelative(-3.137f, -5.648f)
                verticalLineToRelative(5.649f)
                horizontalLineTo(0f)
                verticalLineTo(9.64f)
                horizontalLineToRelative(2.149f)
                lineToRelative(3.267f, 6.025f)
                verticalLineTo(9.641f)
                horizontalLineToRelative(2.047f)
                verticalLineToRelative(9.684f)
                close()
                moveToRelative(2.279f, -9.684f)
                verticalLineTo(0.537f)
                horizontalLineTo(8.61f)
                verticalLineToRelative(9.104f)
                close()
                moveToRelative(0f, 13.822f)
                verticalLineToRelative(-4.138f)
                horizontalLineTo(8.61f)
                verticalLineToRelative(4.138f)
                close()
                moveTo(12.037f, 9.64f)
                curveToRelative(2.395f, 0f, 3.63f, 1.147f, 3.63f, 3.368f)
                verticalLineToRelative(2.918f)
                curveToRelative(0f, 2.28f, -1.19f, 3.398f, -3.63f, 3.398f)
                horizontalLineTo(8.61f)
                verticalLineTo(9.641f)
                close()
                moveToRelative(-0.19f, 7.855f)
                curveToRelative(1.163f, 0f, 1.728f, -0.581f, 1.728f, -1.771f)
                verticalLineToRelative(-2.498f)
                curveToRelative(0f, -1.176f, -0.58f, -1.757f, -1.727f, -1.757f)
                horizontalLineToRelative(-1.03f)
                verticalLineToRelative(6.026f)
                close()
                moveToRelative(9.845f, 1.83f)
                lineToRelative(-1.728f, -3.718f)
                horizontalLineToRelative(-1.161f)
                verticalLineToRelative(3.717f)
                horizontalLineToRelative(-2.15f)
                verticalLineTo(9.641f)
                horizontalLineToRelative(3.384f)
                curveToRelative(2.381f, 0f, 3.513f, 0.944f, 3.513f, 2.962f)
                curveToRelative(0f, 1.335f, -0.493f, 2.134f, -1.597f, 2.613f)
                lineTo(24f, 19.326f)
                close()
                moveToRelative(-1.568f, -5.475f)
                curveToRelative(0.857f, 0f, 1.365f, -0.494f, 1.365f, -1.32f)
                curveToRelative(0f, -0.858f, -0.377f, -1.177f, -1.365f, -1.177f)
                horizontalLineTo(18.76f)
                verticalLineToRelative(2.498f)
                horizontalLineToRelative(1.365f)
                close()
            }
        }.build()
        return _Ndr!!
    }

@Suppress("ObjectPropertyName")
private var _Ndr: ImageVector? = null
