package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SwipeDownAlt: ImageVector
    get() {
        if (_SwipeDownAlt != null) {
            return _SwipeDownAlt!!
        }
        _SwipeDownAlt = ImageVector.Builder(
            name = "SwipeDownAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 13.9f)
                arcToRelative(5f, 5f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(4.27f)
                lineToRelative(-0.88f, -0.88f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, 1.41f)
                lineToRelative(2.59f, 2.59f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineToRelative(2.59f, -2.59f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, -1.41f)
                lineToRelative(-0.89f, 0.88f)
                verticalLineTo(13.9f)
                close()
            }
        }.build()
        return _SwipeDownAlt!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeDownAlt: ImageVector? = null
