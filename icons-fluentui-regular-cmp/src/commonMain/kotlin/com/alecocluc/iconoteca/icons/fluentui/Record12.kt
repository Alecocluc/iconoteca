package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Record12: ImageVector
    get() {
        if (_Record12 != null) {
            return _Record12!!
        }
        _Record12 = ImageVector.Builder(
            name = "Record12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 9f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, 6f)
                close()
                moveToRelative(5f, -3f)
                arcTo(5f, 5f, 0f, true, true, 1f, 6f)
                arcToRelative(5f, 5f, 0f, false, true, 10f, 0f)
                close()
                moveToRelative(-1f, 0f)
                arcToRelative(4f, 4f, 0f, true, false, -8f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                close()
            }
        }.build()
        return _Record12!!
    }

@Suppress("ObjectPropertyName")
private var _Record12: ImageVector? = null
