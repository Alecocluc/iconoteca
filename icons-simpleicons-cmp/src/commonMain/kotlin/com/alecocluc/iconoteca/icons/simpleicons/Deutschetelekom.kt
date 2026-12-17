package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Deutschetelekom: ImageVector
    get() {
        if (_Deutschetelekom != null) {
            return _Deutschetelekom!!
        }
        _Deutschetelekom = ImageVector.Builder(
            name = "Deutschetelekom",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.722f, 15.84f)
                horizontalLineToRelative(-4.8f)
                verticalLineToRelative(-4.8f)
                horizontalLineToRelative(4.791f)
                verticalLineToRelative(4.8f)
                close()
                moveTo(1.922f, 0f)
                verticalLineToRelative(8.16f)
                horizontalLineTo(3.36f)
                verticalLineToRelative(-0.236f)
                curveToRelative(0f, -3.844f, 2.159f, -6.24f, 6.239f, -6.24f)
                horizontalLineToRelative(0.237f)
                verticalLineToRelative(17.279f)
                curveToRelative(0f, 2.396f, -0.957f, 3.36f, -3.36f, 3.36f)
                horizontalLineToRelative(-0.72f)
                verticalLineTo(24f)
                horizontalLineToRelative(12.478f)
                verticalLineToRelative(-1.676f)
                horizontalLineToRelative(-0.72f)
                curveToRelative(-2.395f, 0f, -3.36f, -0.957f, -3.36f, -3.361f)
                verticalLineTo(1.676f)
                horizontalLineToRelative(0.237f)
                curveToRelative(4.08f, 0f, 6.239f, 2.396f, 6.239f, 6.24f)
                verticalLineToRelative(0.236f)
                horizontalLineToRelative(1.439f)
                verticalLineTo(0f)
                close()
                moveToRelative(15.356f, 15.84f)
                horizontalLineToRelative(4.8f)
                verticalLineToRelative(-4.8f)
                horizontalLineToRelative(-4.791f)
                verticalLineToRelative(4.8f)
                close()
            }
        }.build()
        return _Deutschetelekom!!
    }

@Suppress("ObjectPropertyName")
private var _Deutschetelekom: ImageVector? = null
