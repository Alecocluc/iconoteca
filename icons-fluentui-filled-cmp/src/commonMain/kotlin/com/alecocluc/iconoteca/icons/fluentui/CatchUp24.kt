package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CatchUp24: ImageVector
    get() {
        if (_CatchUp24 != null) {
            return _CatchUp24!!
        }
        _CatchUp24 = ImageVector.Builder(
            name = "CatchUp24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.37f, 7.27f)
                arcToRelative(2f, 2f, 0f, false, false, -3.73f, 0.01f)
                lineToRelative(-1.2f, 3.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.47f, 0.32f)
                horizontalLineToRelative(-1.4f)
                arcToRelative(2f, 2f, 0f, true, false, 0.28f, 2f)
                horizontalLineToRelative(1.12f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.33f, -1.6f)
                lineTo(9.51f, 8f)
                lineToRelative(3.22f, 8.23f)
                arcToRelative(2f, 2f, 0f, false, false, 3.67f, 0.13f)
                lineToRelative(1.6f, -3.32f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.44f, -0.29f)
                horizontalLineToRelative(0.7f)
                arcToRelative(2f, 2f, 0f, true, false, 0.3f, -2f)
                horizontalLineToRelative(-1f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.25f, 1.42f)
                lineToRelative(-1.6f, 3.33f)
                lineToRelative(-3.22f, -8.23f)
                close()
            }
        }.build()
        return _CatchUp24!!
    }

@Suppress("ObjectPropertyName")
private var _CatchUp24: ImageVector? = null
