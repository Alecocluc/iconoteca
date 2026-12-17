package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Location24: ImageVector
    get() {
        if (_Location24 != null) {
            return _Location24!!
        }
        _Location24 = ImageVector.Builder(
            name = "Location24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.84f, 4.57f)
                arcToRelative(8.7f, 8.7f, 0f, true, true, 12.32f, 12.31f)
                lineToRelative(-1.19f, 1.18f)
                curveToRelative(-0.87f, 0.86f, -2.01f, 1.96f, -3.4f, 3.3f)
                curveToRelative(-0.88f, 0.85f, -2.26f, 0.85f, -3.13f, 0f)
                lineToRelative(-3.5f, -3.39f)
                lineToRelative(-1.1f, -1.09f)
                arcToRelative(8.7f, 8.7f, 0f, false, true, 0f, -12.31f)
                close()
                moveTo(12f, 8f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
            }
        }.build()
        return _Location24!!
    }

@Suppress("ObjectPropertyName")
private var _Location24: ImageVector? = null
