package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Bookmark24: ImageVector
    get() {
        if (_Bookmark24 != null) {
            return _Bookmark24!!
        }
        _Bookmark24 = ImageVector.Builder(
            name = "Bookmark24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.2f, 21.85f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.2f, -0.6f)
                verticalLineToRelative(-15f)
                curveTo(5f, 4.45f, 6.46f, 3f, 8.25f, 3f)
                horizontalLineToRelative(7.5f)
                curveTo(17.55f, 3f, 19f, 4.46f, 19f, 6.25f)
                verticalLineToRelative(15f)
                curveToRelative(0f, 0.6f, -0.7f, 0.96f, -1.19f, 0.6f)
                lineToRelative(-5.8f, -4.18f)
                lineToRelative(-5.82f, 4.18f)
                close()
            }
        }.build()
        return _Bookmark24!!
    }

@Suppress("ObjectPropertyName")
private var _Bookmark24: ImageVector? = null
