package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Communication16: ImageVector
    get() {
        if (_Communication16 != null) {
            return _Communication16!!
        }
        _Communication16 = ImageVector.Builder(
            name = "Communication16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 3.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -3.9f, 9.39f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.05f, 1.06f)
                arcToRelative(7f, 7f, 0f, true, true, 9.9f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                arcTo(5.5f, 5.5f, 0f, false, false, 8f, 3.5f)
                close()
                moveToRelative(0f, 4f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveTo(5.25f, 9f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, 4.7f, 1.94f)
                arcTo(0.75f, 0.75f, 0f, false, false, 11f, 12f)
                arcTo(4.24f, 4.24f, 0f, false, false, 8f, 4.75f)
                arcTo(4.25f, 4.25f, 0f, false, false, 5f, 12f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.05f, -1.06f)
                curveToRelative(-0.5f, -0.5f, -0.8f, -1.18f, -0.8f, -1.94f)
                close()
            }
        }.build()
        return _Communication16!!
    }

@Suppress("ObjectPropertyName")
private var _Communication16: ImageVector? = null
