package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextAlignCenterRotate27024: ImageVector
    get() {
        if (_TextAlignCenterRotate27024 != null) {
            return _TextAlignCenterRotate27024!!
        }
        _TextAlignCenterRotate27024 = ImageVector.Builder(
            name = "TextAlignCenterRotate27024",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 20f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                verticalLineToRelative(14f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                close()
                moveToRelative(12f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                close()
                moveToRelative(-7f, 3f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(18f)
                close()
            }
        }.build()
        return _TextAlignCenterRotate27024!!
    }

@Suppress("ObjectPropertyName")
private var _TextAlignCenterRotate27024: ImageVector? = null
