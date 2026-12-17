package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextDirectionRotate90Left20: ImageVector
    get() {
        if (_TextDirectionRotate90Left20 != null) {
            return _TextDirectionRotate90Left20!!
        }
        _TextDirectionRotate90Left20 = ImageVector.Builder(
            name = "TextDirectionRotate90Left20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 13.5f)
                curveToRelative(0f, 0.2f, -0.13f, 0.4f, -0.32f, 0.47f)
                lineToRelative(-8f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.36f, -0.94f)
                lineToRelative(2.68f, -1f)
                verticalLineToRelative(-3.06f)
                lineToRelative(-2.68f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.36f, -0.94f)
                lineToRelative(8f, 3f)
                curveToRelative(0.2f, 0.07f, 0.32f, 0.26f, 0.32f, 0.47f)
                close()
                moveToRelative(-1.92f, 0f)
                lineTo(12f, 12.35f)
                verticalLineToRelative(2.3f)
                lineToRelative(3.08f, -1.15f)
                close()
                moveTo(5f, 16.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineTo(4.7f)
                lineToRelative(1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-2f, -2f)
                arcTo(0.5f, 0.5f, 0f, false, false, 5.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.35f, 0.15f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineTo(5f, 4.71f)
                verticalLineTo(16.5f)
                close()
                moveToRelative(8f, -7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(4.7f)
                lineToRelative(1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineTo(13f, 4.71f)
                verticalLineTo(9.5f)
                close()
            }
        }.build()
        return _TextDirectionRotate90Left20!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionRotate90Left20: ImageVector? = null
