package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Ory: ImageVector
    get() {
        if (_Ory != null) {
            return _Ory!!
        }
        _Ory = ImageVector.Builder(
            name = "Ory",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 6f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, 12f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                moveToRelative(-6f, -0.75f)
                verticalLineTo(3f)
                lineToRelative(6f, -3f)
                lineToRelative(6f, 3f)
                verticalLineToRelative(2.25f)
                lineToRelative(-6f, -3f)
                close()
                moveToRelative(12f, 13.5f)
                verticalLineTo(21f)
                lineToRelative(-6f, 3f)
                lineToRelative(-6f, -3f)
                verticalLineToRelative(-2.25f)
                lineToRelative(6f, 3f)
                close()
            }
        }.build()
        return _Ory!!
    }

@Suppress("ObjectPropertyName")
private var _Ory: ImageVector? = null
