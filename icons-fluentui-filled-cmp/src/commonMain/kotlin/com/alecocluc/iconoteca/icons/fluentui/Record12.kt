package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Record12: ImageVector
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
                moveTo(6f, 11f)
                arcTo(5f, 5f, 0f, true, false, 6f, 1f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, 10f)
                close()
                moveToRelative(0f, -2f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, 6f)
                close()
            }
        }.build()
        return _Record12!!
    }

@Suppress("ObjectPropertyName")
private var _Record12: ImageVector? = null
