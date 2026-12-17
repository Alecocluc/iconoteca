package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextDirectionRotate315Right20: ImageVector
    get() {
        if (_TextDirectionRotate315Right20 != null) {
            return _TextDirectionRotate315Right20!!
        }
        _TextDirectionRotate315Right20 = ImageVector.Builder(
            name = "TextDirectionRotate315Right20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1.8f)
                lineTo(7.14f, 6.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineTo(11f, 3.71f)
                verticalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(2.72f, 7.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.67f, 0.67f)
                lineToRelative(4f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.9f, -0.45f)
                lineToRelative(-1.17f, -2.34f)
                lineToRelative(2.15f, -2.15f)
                lineToRelative(2.35f, 1.17f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.44f, -0.9f)
                lineToRelative(-8f, -4f)
                close()
                moveTo(7f, 10.3f)
                lineTo(5.3f, 12f)
                lineTo(3.62f, 8.62f)
                lineToRelative(3.37f, 1.68f)
                close()
                moveTo(14.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1.8f)
                lineToRelative(-8.15f, 8.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineTo(17f, 9.71f)
                verticalLineToRelative(1.79f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-3f)
                close()
            }
        }.build()
        return _TextDirectionRotate315Right20!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionRotate315Right20: ImageVector? = null
