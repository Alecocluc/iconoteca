package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Search20: ImageVector
    get() {
        if (_Search20 != null) {
            return _Search20!!
        }
        _Search20 = ImageVector.Builder(
            name = "Search20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.54f, 14.6f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(3.43f, 3.43f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, 1.13f)
                lineToRelative(-0.08f, -0.07f)
                lineToRelative(-3.43f, -3.43f)
                close()
                moveToRelative(0.96f, -5.1f)
                arcToRelative(5f, 5f, 0f, true, false, -10f, 0f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                close()
            }
        }.build()
        return _Search20!!
    }

@Suppress("ObjectPropertyName")
private var _Search20: ImageVector? = null
