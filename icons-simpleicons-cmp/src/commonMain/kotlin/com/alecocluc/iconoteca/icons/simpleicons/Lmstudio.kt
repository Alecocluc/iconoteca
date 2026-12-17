package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Lmstudio: ImageVector
    get() {
        if (_Lmstudio != null) {
            return _Lmstudio!!
        }
        _Lmstudio = ImageVector.Builder(
            name = "Lmstudio",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.6f, 0f)
                arcTo(5.6f, 5.6f, 0f, false, false, 0f, 5.6f)
                verticalLineToRelative(12.8f)
                arcTo(5.6f, 5.6f, 0f, false, false, 5.6f, 24f)
                horizontalLineToRelative(12.8f)
                arcToRelative(5.6f, 5.6f, 0f, false, false, 5.6f, -5.6f)
                verticalLineTo(5.6f)
                arcTo(5.6f, 5.6f, 0f, false, false, 18.4f, 0f)
                close()
                moveToRelative(0f, 2f)
                horizontalLineToRelative(12.8f)
                arcTo(3.6f, 3.6f, 0f, false, true, 22f, 5.6f)
                verticalLineToRelative(12.8f)
                arcToRelative(3.6f, 3.6f, 0f, false, true, -3.6f, 3.6f)
                horizontalLineTo(5.6f)
                arcTo(3.6f, 3.6f, 0f, false, true, 2f, 18.4f)
                verticalLineTo(5.6f)
                arcTo(3.6f, 3.6f, 0f, false, true, 5.6f, 2f)
                moveToRelative(-0.4f, 2.8f)
                arcToRelative(1.2f, 1.2f, 0f, false, false, 0f, 2.4f)
                horizontalLineToRelative(10.4f)
                arcToRelative(1.2f, 1.2f, 0f, false, false, 0f, -2.4f)
                close()
                moveToRelative(3.2f, 4f)
                arcToRelative(1.2f, 1.2f, 0f, false, false, 0f, 2.4f)
                horizontalLineToRelative(10.4f)
                arcToRelative(1.2f, 1.2f, 0f, false, false, 0f, -2.4f)
                close()
                moveToRelative(-3.2f, 4f)
                arcToRelative(1.2f, 1.2f, 0f, false, false, 0f, 2.4f)
                horizontalLineToRelative(10.4f)
                arcToRelative(1.2f, 1.2f, 0f, false, false, 0f, -2.4f)
                close()
                moveToRelative(3.2f, 4f)
                arcToRelative(1.2f, 1.2f, 0f, false, false, 0f, 2.4f)
                horizontalLineToRelative(10.4f)
                arcToRelative(1.2f, 1.2f, 0f, false, false, 0f, -2.4f)
                close()
            }
        }.build()
        return _Lmstudio!!
    }

@Suppress("ObjectPropertyName")
private var _Lmstudio: ImageVector? = null
