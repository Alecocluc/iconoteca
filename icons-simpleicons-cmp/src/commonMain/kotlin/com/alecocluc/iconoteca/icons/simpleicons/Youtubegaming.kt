package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Youtubegaming: ImageVector
    get() {
        if (_Youtubegaming != null) {
            return _Youtubegaming!!
        }
        _Youtubegaming = ImageVector.Builder(
            name = "Youtubegaming",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 13.2f)
                verticalLineToRelative(-6f)
                lineToRelative(-6f, -3.6f)
                lineToRelative(-6f, 3.6f)
                lineToRelative(-6f, -3.6f)
                lineToRelative(-6f, 3.6f)
                verticalLineToRelative(6f)
                lineToRelative(12f, 7.2f)
                close()
                moveTo(8.4f, 10.8f)
                horizontalLineTo(6f)
                verticalLineToRelative(2.4f)
                horizontalLineTo(4.8f)
                verticalLineToRelative(-2.4f)
                horizontalLineTo(2.4f)
                verticalLineTo(9.6f)
                horizontalLineToRelative(2.4f)
                verticalLineTo(7.2f)
                horizontalLineTo(6f)
                verticalLineToRelative(2.4f)
                horizontalLineToRelative(2.4f)
                close()
                moveToRelative(7.2f, 2.4f)
                arcToRelative(1.2f, 1.2f, 0f, false, true, -1.2f, -1.2f)
                curveToRelative(0f, -0.66f, 0.54f, -1.2f, 1.2f, -1.2f)
                curveToRelative(0.66f, 0f, 1.2f, 0.54f, 1.2f, 1.2f)
                curveToRelative(0f, 0.66f, -0.54f, 1.2f, -1.2f, 1.2f)
                close()
                moveToRelative(3.6f, -2.4f)
                arcTo(1.2f, 1.2f, 0f, false, true, 18f, 9.6f)
                curveToRelative(0f, -0.66f, 0.54f, -1.2f, 1.2f, -1.2f)
                curveToRelative(0.66f, 0f, 1.2f, 0.54f, 1.2f, 1.2f)
                curveToRelative(0f, 0.66f, -0.54f, 1.2f, -1.2f, 1.2f)
                close()
            }
        }.build()
        return _Youtubegaming!!
    }

@Suppress("ObjectPropertyName")
private var _Youtubegaming: ImageVector? = null
