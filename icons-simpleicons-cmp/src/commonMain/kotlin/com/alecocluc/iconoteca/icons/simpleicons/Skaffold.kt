package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Skaffold: ImageVector
    get() {
        if (_Skaffold != null) {
            return _Skaffold!!
        }
        _Skaffold = ImageVector.Builder(
            name = "Skaffold",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.602f, 20.097f)
                horizontalLineTo(24f)
                verticalLineToRelative(3.836f)
                horizontalLineTo(6.602f)
                verticalLineToRelative(-3.836f)
                close()
                moveToRelative(-2.766f, -6.692f)
                horizontalLineToRelative(13.562f)
                verticalLineToRelative(3.837f)
                horizontalLineTo(0f)
                verticalLineTo(6.714f)
                horizontalLineToRelative(3.836f)
                verticalLineToRelative(6.691f)
                close()
                moveToRelative(13.562f, -9.502f)
                horizontalLineTo(0f)
                verticalLineTo(0.067f)
                horizontalLineToRelative(17.398f)
                verticalLineToRelative(3.836f)
                close()
                moveToRelative(2.766f, 6.692f)
                horizontalLineTo(6.602f)
                verticalLineTo(6.758f)
                horizontalLineTo(24f)
                verticalLineToRelative(10.528f)
                horizontalLineToRelative(-3.836f)
                verticalLineToRelative(-6.691f)
                close()
            }
        }.build()
        return _Skaffold!!
    }

@Suppress("ObjectPropertyName")
private var _Skaffold: ImageVector? = null
