package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextDirectionVertical24: ImageVector
    get() {
        if (_TextDirectionVertical24 != null) {
            return _TextDirectionVertical24!!
        }
        _TextDirectionVertical24 = ImageVector.Builder(
            name = "TextDirectionVertical24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(13.59f)
                lineToRelative(-0.3f, -0.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(2f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineToRelative(2f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.42f)
                lineToRelative(-0.3f, 0.3f)
                verticalLineTo(4f)
                close()
                moveToRelative(9.17f, -0.38f)
                arcToRelative(1f, 1f, 0f, false, false, -1.84f, 0f)
                lineToRelative(-3.75f, 9f)
                arcToRelative(1f, 1f, 0f, true, false, 1.84f, 0.76f)
                lineToRelative(1f, -2.38f)
                horizontalLineToRelative(3.66f)
                lineToRelative(1f, 2.38f)
                arcToRelative(1f, 1f, 0f, false, false, 1.84f, -0.76f)
                lineToRelative(-3.75f, -9f)
                close()
                moveTo(17.25f, 9f)
                horizontalLineToRelative(-2f)
                lineToRelative(1f, -2.4f)
                lineToRelative(1f, 2.4f)
                close()
                moveTo(16f, 14f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2.59f)
                lineToRelative(-0.3f, -0.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(2f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineToRelative(2f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.42f)
                lineToRelative(-0.3f, 0.3f)
                verticalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
            }
        }.build()
        return _TextDirectionVertical24!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionVertical24: ImageVector? = null
