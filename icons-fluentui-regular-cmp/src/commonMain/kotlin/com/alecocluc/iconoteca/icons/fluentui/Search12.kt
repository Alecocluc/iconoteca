package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Search12: ImageVector
    get() {
        if (_Search12 != null) {
            return _Search12!!
        }
        _Search12 = ImageVector.Builder(
            name = "Search12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 1f)
                arcToRelative(4f, 4f, 0f, true, false, 2.45f, 7.16f)
                lineToRelative(2.7f, 2.7f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.71f)
                lineToRelative(-2.69f, -2.7f)
                arcTo(4f, 4f, 0f, false, false, 5f, 1f)
                close()
                moveTo(2f, 5f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
            }
        }.build()
        return _Search12!!
    }

@Suppress("ObjectPropertyName")
private var _Search12: ImageVector? = null
