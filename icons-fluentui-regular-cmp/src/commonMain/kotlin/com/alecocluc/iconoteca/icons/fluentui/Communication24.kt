package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Communication24: ImageVector
    get() {
        if (_Communication24 != null) {
            return _Communication24!!
        }
        _Communication24 = ImageVector.Builder(
            name = "Communication24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 4.5f)
                arcTo(8.5f, 8.5f, 0f, false, false, 5.98f, 19f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                arcToRelative(10f, 10f, 0f, true, true, 14.15f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.05f, -1.05f)
                arcTo(8.5f, 8.5f, 0f, false, false, 12f, 4.5f)
                close()
                moveTo(12f, 8f)
                arcToRelative(5f, 5f, 0f, false, false, -3.53f, 8.54f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, 9.19f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.07f, -1.06f)
                arcTo(5f, 5f, 0f, false, false, 12f, 8f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
                moveTo(11f, 13f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
            }
        }.build()
        return _Communication24!!
    }

@Suppress("ObjectPropertyName")
private var _Communication24: ImageVector? = null
