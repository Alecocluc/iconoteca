package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextDirectionRotate315Right24: ImageVector
    get() {
        if (_TextDirectionRotate315Right24 != null) {
            return _TextDirectionRotate315Right24!!
        }
        _TextDirectionRotate315Right24 = ImageVector.Builder(
            name = "TextDirectionRotate315Right24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 2f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(0.09f)
                lineTo(8.54f, 7.04f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.42f)
                lineTo(13f, 5.4f)
                verticalLineToRelative(0.09f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-2.5f)
                close()
                moveTo(3.43f, 7.6f)
                arcTo(1f, 1f, 0f, false, false, 2.1f, 8.93f)
                lineToRelative(4.5f, 9.5f)
                arcToRelative(1f, 1f, 0f, true, false, 1.8f, -0.86f)
                lineToRelative(-1.14f, -2.41f)
                lineToRelative(2.4f, -2.4f)
                lineToRelative(2.41f, 1.14f)
                arcToRelative(1f, 1f, 0f, true, false, 0.86f, -1.8f)
                lineToRelative(-9.5f, -4.5f)
                close()
                moveToRelative(4.3f, 4.25f)
                lineToRelative(-1.38f, 1.39f)
                lineTo(5.1f, 10.6f)
                lineToRelative(2.64f, 1.25f)
                close()
                moveTo(18.5f, 9f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(0.09f)
                lineToRelative(-9.3f, 9.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.4f)
                lineTo(20f, 12.42f)
                verticalLineToRelative(0.09f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-2.5f)
                close()
            }
        }.build()
        return _TextDirectionRotate315Right24!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionRotate315Right24: ImageVector? = null
