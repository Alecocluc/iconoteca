package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextDirectionRotate90Left24: ImageVector
    get() {
        if (_TextDirectionRotate90Left24 != null) {
            return _TextDirectionRotate90Left24!!
        }
        _TextDirectionRotate90Left24 = ImageVector.Builder(
            name = "TextDirectionRotate90Left24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(20.38f, 15.33f)
                lineToRelative(-9f, -3.75f)
                arcToRelative(1f, 1f, 0f, true, false, -0.76f, 1.84f)
                lineToRelative(2.38f, 1f)
                verticalLineToRelative(3.66f)
                lineToRelative(-2.38f, 1f)
                arcToRelative(1f, 1f, 0f, false, false, 0.76f, 1.84f)
                lineToRelative(9f, -3.75f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.84f)
                close()
                moveTo(15f, 15.25f)
                lineToRelative(2.4f, 1f)
                lineToRelative(-2.4f, 1f)
                verticalLineToRelative(-2f)
                close()
                moveTo(8f, 20f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(6.41f)
                lineToRelative(-0.3f, 0.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.42f)
                lineToRelative(2f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                lineToRelative(2f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 1.42f)
                lineTo(8f, 6.4f)
                verticalLineTo(20f)
                close()
                moveToRelative(8f, -9f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(6.41f)
                lineToRelative(-0.3f, 0.3f)
                arcToRelative(1f, 1f, 0f, true, true, -1.4f, -1.42f)
                lineToRelative(2f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                lineToRelative(2f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 1.42f)
                lineToRelative(-0.3f, -0.3f)
                verticalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                close()
            }
        }.build()
        return _TextDirectionRotate90Left24!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionRotate90Left24: ImageVector? = null
