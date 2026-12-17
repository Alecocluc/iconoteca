package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Transportforlondon: ImageVector
    get() {
        if (_Transportforlondon != null) {
            return _Transportforlondon!!
        }
        _Transportforlondon = ImageVector.Builder(
            name = "Transportforlondon",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2.25f)
                arcToRelative(9.73f, 9.73f, 0f, false, false, -9.49f, 7.5f)
                horizontalLineTo(0f)
                verticalLineToRelative(4.5f)
                horizontalLineToRelative(2.51f)
                arcToRelative(9.73f, 9.73f, 0f, false, false, 9.49f, 7.5f)
                curveToRelative(4.62f, 0f, 8.48f, -3.2f, 9.49f, -7.5f)
                horizontalLineTo(24f)
                verticalLineToRelative(-4.5f)
                horizontalLineToRelative(-2.51f)
                arcTo(9.73f, 9.73f, 0f, false, false, 12f, 2.25f)
                close()
                moveTo(12f, 6f)
                curveToRelative(2.5f, 0f, 4.66f, 1.56f, 5.56f, 3.75f)
                horizontalLineTo(6.44f)
                arcTo(6.02f, 6.02f, 0f, false, true, 12f, 6f)
                close()
                moveToRelative(-5.56f, 8.25f)
                horizontalLineToRelative(11.12f)
                arcTo(6.02f, 6.02f, 0f, false, true, 12f, 18f)
                arcToRelative(6.02f, 6.02f, 0f, false, true, -5.56f, -3.75f)
                close()
            }
        }.build()
        return _Transportforlondon!!
    }

@Suppress("ObjectPropertyName")
private var _Transportforlondon: ImageVector? = null
