package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Hyperskill: ImageVector
    get() {
        if (_Hyperskill != null) {
            return _Hyperskill!!
        }
        _Hyperskill = ImageVector.Builder(
            name = "Hyperskill",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 22.6f)
                arcToRelative(1.4f, 1.4f, 0f, false, true, -1.4f, 1.4f)
                horizontalLineToRelative(-1.2f)
                arcToRelative(1.4f, 1.4f, 0f, false, true, -1.4f, -1.4f)
                verticalLineTo(1.4f)
                arcTo(1.4f, 1.4f, 0f, false, true, 19.4f, 0f)
                horizontalLineToRelative(1.2f)
                arcTo(1.4f, 1.4f, 0f, false, true, 22f, 1.4f)
                close()
                moveToRelative(-8f, -14f)
                arcToRelative(1.4f, 1.4f, 0f, false, true, -1.4f, 1.4f)
                horizontalLineToRelative(-1.2f)
                arcTo(1.4f, 1.4f, 0f, false, true, 10f, 8.6f)
                verticalLineTo(3.4f)
                arcTo(1.4f, 1.4f, 0f, false, true, 11.4f, 2f)
                horizontalLineToRelative(1.2f)
                arcTo(1.4f, 1.4f, 0f, false, true, 14f, 3.4f)
                close()
                moveToRelative(-8.001f, 8f)
                arcToRelative(1.4f, 1.4f, 0f, false, true, -1.4f, 1.4f)
                horizontalLineTo(3.4f)
                arcTo(1.4f, 1.4f, 0f, false, true, 2f, 16.6f)
                verticalLineTo(7.4f)
                arcTo(1.4f, 1.4f, 0f, false, true, 3.4f, 6f)
                horizontalLineToRelative(1.2f)
                arcTo(1.4f, 1.4f, 0f, false, true, 6f, 7.4f)
                verticalLineToRelative(9.2f)
                close()
                moveToRelative(8.001f, 4f)
                arcToRelative(1.4f, 1.4f, 0f, false, true, -1.4f, 1.4f)
                horizontalLineToRelative(-1.2f)
                arcToRelative(1.4f, 1.4f, 0f, false, true, -1.4f, -1.4f)
                verticalLineToRelative(-5.2f)
                arcToRelative(1.4f, 1.4f, 0f, false, true, 1.4f, -1.4f)
                horizontalLineToRelative(1.2f)
                arcToRelative(1.4f, 1.4f, 0f, false, true, 1.4f, 1.4f)
                close()
            }
        }.build()
        return _Hyperskill!!
    }

@Suppress("ObjectPropertyName")
private var _Hyperskill: ImageVector? = null
