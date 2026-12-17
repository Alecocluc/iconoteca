package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Telefonica: ImageVector
    get() {
        if (_Telefonica != null) {
            return _Telefonica!!
        }
        _Telefonica = ImageVector.Builder(
            name = "Telefonica",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.162f, 3.581f)
                arcToRelative(3.581f, 3.581f, 0f, true, false, -7.162f, 0f)
                arcToRelative(3.581f, 3.581f, 0f, false, false, 7.162f, 0f)
                moveToRelative(8.419f, 0f)
                arcToRelative(3.581f, 3.581f, 0f, true, false, -7.162f, 0f)
                arcToRelative(3.581f, 3.581f, 0f, false, false, 7.162f, 0f)
                moveToRelative(8.419f, 0f)
                arcToRelative(3.581f, 3.581f, 0f, true, false, -7.162f, 0f)
                arcToRelative(3.581f, 3.581f, 0f, false, false, 7.162f, 0f)
                moveTo(15.581f, 12f)
                arcToRelative(3.581f, 3.581f, 0f, true, false, -7.162f, 0f)
                arcToRelative(3.581f, 3.581f, 0f, false, false, 7.162f, 0f)
                moveToRelative(0f, 8.419f)
                arcToRelative(3.581f, 3.581f, 0f, true, false, -7.162f, 0f)
                arcToRelative(3.581f, 3.581f, 0f, false, false, 7.162f, 0f)
            }
        }.build()
        return _Telefonica!!
    }

@Suppress("ObjectPropertyName")
private var _Telefonica: ImageVector? = null
