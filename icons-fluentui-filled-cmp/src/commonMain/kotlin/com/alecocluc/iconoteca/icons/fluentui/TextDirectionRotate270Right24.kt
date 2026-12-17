package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextDirectionRotate270Right24: ImageVector
    get() {
        if (_TextDirectionRotate270Right24 != null) {
            return _TextDirectionRotate270Right24!!
        }
        _TextDirectionRotate270Right24 = ImageVector.Builder(
            name = "TextDirectionRotate270Right24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.7f, 5.3f)
                arcToRelative(1f, 1f, 0f, true, true, -1.4f, 1.4f)
                lineToRelative(-0.3f, -0.29f)
                verticalLineTo(20f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(6.41f)
                lineToRelative(-0.3f, 0.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.42f)
                lineToRelative(2f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                lineToRelative(2f, 2f)
                close()
                moveTo(3.63f, 17.16f)
                lineToRelative(9f, 3.75f)
                arcToRelative(1f, 1f, 0f, true, false, 0.76f, -1.84f)
                lineToRelative(-2.38f, -1f)
                verticalLineToRelative(-3.66f)
                lineToRelative(2.38f, -1f)
                arcToRelative(1f, 1f, 0f, false, false, -0.76f, -1.84f)
                lineToRelative(-9f, 3.75f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.84f)
                close()
                moveToRelative(5.38f, 0.08f)
                lineToRelative(-2.4f, -1f)
                lineToRelative(2.4f, -1f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(1.7f, -10.54f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.42f)
                lineToRelative(-2f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineToRelative(-2f, 2f)
                arcToRelative(1f, 1f, 0f, true, false, 1.4f, 1.42f)
                lineToRelative(0.3f, -0.3f)
                verticalLineTo(10f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(6.41f)
                lineToRelative(0.3f, 0.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                close()
            }
        }.build()
        return _TextDirectionRotate270Right24!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionRotate270Right24: ImageVector? = null
