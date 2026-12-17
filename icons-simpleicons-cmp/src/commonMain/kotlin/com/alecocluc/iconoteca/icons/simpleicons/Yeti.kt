package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Yeti: ImageVector
    get() {
        if (_Yeti != null) {
            return _Yeti!!
        }
        _Yeti = ImageVector.Builder(
            name = "Yeti",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.575f, 8.582f)
                verticalLineToRelative(1.685f)
                horizontalLineToRelative(2.183f)
                verticalLineToRelative(5.15f)
                horizontalLineToRelative(2.14f)
                verticalLineToRelative(-5.15f)
                horizontalLineToRelative(2.183f)
                verticalLineTo(8.583f)
                horizontalLineToRelative(-6.505f)
                close()
                moveTo(0f, 8.582f)
                lineToRelative(2.699f, 3.972f)
                verticalLineToRelative(2.864f)
                horizontalLineToRelative(2.144f)
                verticalLineToRelative(-2.864f)
                lineToRelative(2.693f, -3.971f)
                horizontalLineTo(5.172f)
                lineToRelative(-1.398f, 2.305f)
                lineToRelative(-1.397f, -2.305f)
                close()
                moveToRelative(8.022f, 0f)
                verticalLineToRelative(6.836f)
                horizontalLineToRelative(5.84f)
                verticalLineToRelative(-1.663f)
                horizontalLineToRelative(-3.694f)
                verticalLineToRelative(-0.974f)
                horizontalLineTo(13.3f)
                verticalLineToRelative(-1.54f)
                horizontalLineToRelative(-3.132f)
                verticalLineToRelative(-0.974f)
                horizontalLineToRelative(3.589f)
                verticalLineTo(8.583f)
                close()
                moveToRelative(13.832f, 0f)
                lineToRelative(0.001f, 6.836f)
                horizontalLineTo(24f)
                verticalLineTo(8.583f)
                close()
            }
        }.build()
        return _Yeti!!
    }

@Suppress("ObjectPropertyName")
private var _Yeti: ImageVector? = null
