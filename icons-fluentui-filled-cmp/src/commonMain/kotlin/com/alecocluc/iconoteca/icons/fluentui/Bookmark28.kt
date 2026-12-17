package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Bookmark28: ImageVector
    get() {
        if (_Bookmark28 != null) {
            return _Bookmark28!!
        }
        _Bookmark28 = ImageVector.Builder(
            name = "Bookmark28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.25f, 3.5f)
                arcTo(3.25f, 3.25f, 0f, false, false, 6f, 6.75f)
                verticalLineToRelative(18f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.2f, 0.6f)
                lineToRelative(6.8f, -5.16f)
                lineToRelative(6.8f, 5.16f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.2f, -0.6f)
                verticalLineToRelative(-18f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineToRelative(-9.5f)
                close()
            }
        }.build()
        return _Bookmark28!!
    }

@Suppress("ObjectPropertyName")
private var _Bookmark28: ImageVector? = null
