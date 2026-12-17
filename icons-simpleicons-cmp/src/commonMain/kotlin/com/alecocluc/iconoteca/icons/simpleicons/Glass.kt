package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Glass: ImageVector
    get() {
        if (_Glass != null) {
            return _Glass!!
        }
        _Glass = ImageVector.Builder(
            name = "Glass",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 0f)
                verticalLineToRelative(24f)
                arcTo(12f, 12f, 0f, false, true, 0f, 12f)
                arcTo(12f, 12f, 0f, false, true, 11f, 0f)
                moveToRelative(13f, 13f)
                arcToRelative(11f, 11f, 0f, false, true, -11f, 11f)
                verticalLineTo(13f)
                close()
                moveToRelative(-5.5f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -11f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 11f)
            }
        }.build()
        return _Glass!!
    }

@Suppress("ObjectPropertyName")
private var _Glass: ImageVector? = null
