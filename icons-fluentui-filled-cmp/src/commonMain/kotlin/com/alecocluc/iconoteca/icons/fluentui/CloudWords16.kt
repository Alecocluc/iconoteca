package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CloudWords16: ImageVector
    get() {
        if (_CloudWords16 != null) {
            return _CloudWords16!!
        }
        _CloudWords16 = ImageVector.Builder(
            name = "CloudWords16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 3f)
                arcToRelative(4f, 4f, 0f, false, false, -3.97f, 3.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0.22f, 6.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0.22f, -6.5f)
                arcTo(4f, 4f, 0f, false, false, 8f, 3f)
                close()
                moveTo(7f, 6f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveTo(4f, 9.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(9.5f, 9f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
            }
        }.build()
        return _CloudWords16!!
    }

@Suppress("ObjectPropertyName")
private var _CloudWords16: ImageVector? = null
