package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextDirectionRotate90Right20: ImageVector
    get() {
        if (_TextDirectionRotate90Right20 != null) {
            return _TextDirectionRotate90Right20!!
        }
        _TextDirectionRotate90Right20 = ImageVector.Builder(
            name = "TextDirectionRotate90Right20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.32f, -0.47f)
                lineToRelative(-8f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.36f, 0.94f)
                lineToRelative(2.68f, 1f)
                verticalLineToRelative(3.06f)
                lineToRelative(-2.68f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.36f, 0.94f)
                lineToRelative(8f, -3f)
                arcTo(0.5f, 0.5f, 0f, false, false, 17f, 6.5f)
                close()
                moveToRelative(-1.92f, 0f)
                lineTo(12f, 7.65f)
                verticalLineToRelative(-2.3f)
                lineToRelative(3.08f, 1.15f)
                close()
                moveTo(5f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(11.8f)
                lineToRelative(1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, 0.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, -0.15f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineTo(5f, 15.29f)
                verticalLineTo(3.5f)
                close()
                moveToRelative(8f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(4.8f)
                lineToRelative(1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineTo(13f, 15.29f)
                verticalLineTo(10.5f)
                close()
            }
        }.build()
        return _TextDirectionRotate90Right20!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionRotate90Right20: ImageVector? = null
