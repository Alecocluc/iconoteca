package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Fizz: ImageVector
    get() {
        if (_Fizz != null) {
            return _Fizz!!
        }
        _Fizz = ImageVector.Builder(
            name = "Fizz",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.822f, 17.813f)
                horizontalLineToRelative(3.274f)
                verticalLineToRelative(-7.228f)
                horizontalLineTo(5.822f)
                close()
                moveToRelative(4.298f, -7.228f)
                verticalLineToRelative(2.841f)
                horizontalLineToRelative(2.107f)
                lineToRelative(-2.243f, 4.387f)
                horizontalLineToRelative(6.779f)
                verticalLineToRelative(-2.824f)
                horizontalLineToRelative(-2.24f)
                lineToRelative(2.24f, -4.399f)
                horizontalLineToRelative(-6.644f)
                verticalLineToRelative(-0.005f)
                close()
                moveToRelative(13.88f, 0f)
                horizontalLineToRelative(-6.762f)
                verticalLineToRelative(2.841f)
                horizontalLineToRelative(2.241f)
                lineToRelative(-2.24f, 4.387f)
                horizontalLineToRelative(6.633f)
                verticalLineToRelative(-2.824f)
                horizontalLineTo(21.76f)
                close()
                moveTo(6.633f, 6.966f)
                lineToRelative(-1.23f, 2.736f)
                arcToRelative(1.587f, 1.587f, 0f, false, false, -0.955f, -0.324f)
                curveToRelative(-0.56f, 0f, -1.012f, 0.363f, -1.012f, 1.125f)
                verticalLineToRelative(0.038f)
                horizontalLineTo(5.13f)
                verticalLineToRelative(2.858f)
                horizontalLineTo(3.43f)
                verticalLineToRelative(4.414f)
                horizontalLineTo(0f)
                verticalLineToRelative(-7.804f)
                curveToRelative(0f, -2.292f, 1.737f, -3.822f, 3.895f, -3.822f)
                curveToRelative(1.056f, 0f, 2.023f, 0.351f, 2.738f, 0.779f)
                close()
            }
        }.build()
        return _Fizz!!
    }

@Suppress("ObjectPropertyName")
private var _Fizz: ImageVector? = null
