package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.V2ex: ImageVector
    get() {
        if (_V2ex != null) {
            return _V2ex!!
        }
        _V2ex = ImageVector.Builder(
            name = "V2ex",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0.671f, 1.933f)
                horizontalLineToRelative(13.821f)
                arcToRelative(1.342f, 1.342f, 0f, false, true, 0.98f, 0.425f)
                lineToRelative(8.166f, 8.725f)
                arcToRelative(1.342f, 1.342f, 0f, false, true, 0f, 1.834f)
                lineToRelative(-8.166f, 8.724f)
                arcToRelative(1.342f, 1.342f, 0f, false, true, -0.98f, 0.426f)
                horizontalLineTo(0.673f)
                arcTo(0.671f, 0.671f, 0f, false, true, 0f, 21.395f)
                verticalLineToRelative(-6.878f)
                horizontalLineToRelative(13.19f)
                lineToRelative(2.276f, -2.28f)
                arcToRelative(0.336f, 0.336f, 0f, false, false, 0f, -0.474f)
                lineToRelative(-2.276f, -2.28f)
                horizontalLineTo(0f)
                verticalLineTo(2.604f)
                arcToRelative(0.671f, 0.671f, 0f, false, true, 0.671f, -0.671f)
                close()
            }
        }.build()
        return _V2ex!!
    }

@Suppress("ObjectPropertyName")
private var _V2ex: ImageVector? = null
