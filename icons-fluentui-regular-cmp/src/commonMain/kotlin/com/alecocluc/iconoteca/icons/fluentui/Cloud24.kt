package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Cloud24: ImageVector
    get() {
        if (_Cloud24 != null) {
            return _Cloud24!!
        }
        _Cloud24 = ImageVector.Builder(
            name = "Cloud24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 5.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, 4.29f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, 0.71f)
                horizontalLineTo(6.5f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                horizontalLineToRelative(11f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                horizontalLineToRelative(-0.26f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, -0.71f)
                arcTo(4.5f, 4.5f, 0f, false, false, 12f, 5.5f)
                close()
                moveTo(6.08f, 9.02f)
                arcToRelative(6f, 6f, 0f, false, true, 11.84f, 0f)
                arcTo(4.5f, 4.5f, 0f, false, true, 17.5f, 18f)
                horizontalLineToRelative(-11f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.42f, -8.98f)
                close()
            }
        }.build()
        return _Cloud24!!
    }

@Suppress("ObjectPropertyName")
private var _Cloud24: ImageVector? = null
