package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Abbott: ImageVector
    get() {
        if (_Abbott != null) {
            return _Abbott!!
        }
        _Abbott = ImageVector.Builder(
            name = "Abbott",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.812f, 2.4f)
                horizontalLineTo(0f)
                verticalLineToRelative(3.197f)
                horizontalLineToRelative(19.773f)
                verticalLineTo(5.6f)
                arcToRelative(1.03f, 1.03f, 0f, false, true, 1.032f, 1.031f)
                verticalLineToRelative(10.742f)
                lineToRelative(-0.004f, 0.007f)
                arcToRelative(1.034f, 1.034f, 0f, false, true, -1.034f, 1.025f)
                horizontalLineTo(4.23f)
                curveToRelative(-0.569f, 0f, -1.033f, -0.46f, -1.033f, -1.033f)
                verticalLineToRelative(-4.34f)
                curveToRelative(0f, -0.57f, 0.464f, -1.032f, 1.033f, -1.032f)
                horizontalLineTo(17.6f)
                verticalLineTo(8.803f)
                horizontalLineTo(3.188f)
                arcTo(3.185f, 3.185f, 0f, false, false, 0f, 11.99f)
                verticalLineToRelative(6.423f)
                arcTo(3.188f, 3.188f, 0f, false, false, 3.188f, 21.6f)
                horizontalLineToRelative(17.624f)
                arcTo(3.187f, 3.187f, 0f, false, false, 24f, 18.412f)
                verticalLineTo(5.587f)
                arcTo(3.186f, 3.186f, 0f, false, false, 20.812f, 2.4f)
            }
        }.build()
        return _Abbott!!
    }

@Suppress("ObjectPropertyName")
private var _Abbott: ImageVector? = null
