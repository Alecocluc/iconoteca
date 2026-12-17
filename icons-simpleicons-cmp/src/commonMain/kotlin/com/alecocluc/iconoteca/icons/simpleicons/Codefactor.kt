package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Codefactor: ImageVector
    get() {
        if (_Codefactor != null) {
            return _Codefactor!!
        }
        _Codefactor = ImageVector.Builder(
            name = "Codefactor",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.375f, 2.65f)
                arcToRelative(2.64f, 2.64f, 0f, false, true, -2.62f, 2.65f)
                arcToRelative(2.64f, 2.64f, 0f, false, true, -2.63f, -2.65f)
                arcTo(2.64f, 2.64f, 0f, false, true, 2.755f, 0f)
                arcToRelative(2.64f, 2.64f, 0f, false, true, 2.62f, 2.65f)
                close()
                moveToRelative(0f, 9.35f)
                arcToRelative(2.64f, 2.64f, 0f, false, true, -2.62f, 2.65f)
                arcTo(2.64f, 2.64f, 0f, false, true, 0.125f, 12f)
                arcToRelative(2.64f, 2.64f, 0f, false, true, 2.63f, -2.65f)
                arcTo(2.64f, 2.64f, 0f, false, true, 5.375f, 12f)
                close()
                moveToRelative(0f, 9.35f)
                arcTo(2.64f, 2.64f, 0f, false, true, 2.755f, 24f)
                arcToRelative(2.64f, 2.64f, 0f, false, true, -2.63f, -2.65f)
                arcToRelative(2.64f, 2.64f, 0f, false, true, 2.63f, -2.65f)
                arcToRelative(2.64f, 2.64f, 0f, false, true, 2.62f, 2.65f)
                close()
                moveTo(11.315f, 0f)
                arcToRelative(2.64f, 2.64f, 0f, false, false, -2.61f, 2.65f)
                arcToRelative(2.64f, 2.64f, 0f, false, false, 2.6f, 2.65f)
                horizontalLineToRelative(9.94f)
                arcToRelative(2.64f, 2.64f, 0f, false, false, 2.63f, -2.65f)
                arcTo(2.64f, 2.64f, 0f, false, false, 21.255f, 0f)
                close()
                moveToRelative(-2.61f, 12f)
                arcToRelative(2.64f, 2.64f, 0f, false, true, 2.62f, -2.65f)
                horizontalLineToRelative(5.68f)
                arcToRelative(2.64f, 2.64f, 0f, false, true, 2.6f, 2.65f)
                arcToRelative(2.64f, 2.64f, 0f, false, true, -2.6f, 2.65f)
                horizontalLineToRelative(-5.7f)
                arcToRelative(2.64f, 2.64f, 0f, false, true, -2.6f, -2.65f)
                close()
            }
        }.build()
        return _Codefactor!!
    }

@Suppress("ObjectPropertyName")
private var _Codefactor: ImageVector? = null
