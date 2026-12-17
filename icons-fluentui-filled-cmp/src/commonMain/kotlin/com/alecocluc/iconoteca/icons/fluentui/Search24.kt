package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Search24: ImageVector
    get() {
        if (_Search24 != null) {
            return _Search24!!
        }
        _Search24 = ImageVector.Builder(
            name = "Search24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.84f, 17.37f)
                arcToRelative(8f, 8f, 0f, true, true, 1.43f, -1.4f)
                lineToRelative(4.43f, 4.31f)
                arcToRelative(1f, 1f, 0f, true, true, -1.4f, 1.44f)
                lineToRelative(-4.46f, -4.35f)
                close()
                moveTo(17f, 11f)
                arcToRelative(6f, 6f, 0f, true, false, -12f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                close()
            }
        }.build()
        return _Search24!!
    }

@Suppress("ObjectPropertyName")
private var _Search24: ImageVector? = null
