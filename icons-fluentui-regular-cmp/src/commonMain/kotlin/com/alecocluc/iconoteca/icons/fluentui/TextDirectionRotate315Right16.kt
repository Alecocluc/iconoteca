package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextDirectionRotate315Right16: ImageVector
    get() {
        if (_TextDirectionRotate315Right16 != null) {
            return _TextDirectionRotate315Right16!!
        }
        _TextDirectionRotate315Right16 = ImageVector.Builder(
            name = "TextDirectionRotate315Right16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 6f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(7.7f)
                lineToRelative(-7.15f, 7.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(13.29f, 7f)
                horizontalLineTo(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2.5f)
                close()
                moveTo(1.15f, 5.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.56f, -0.1f)
                lineToRelative(6.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.42f, 0.9f)
                lineToRelative(-1.95f, -0.9f)
                lineToRelative(-1.79f, 1.8f)
                lineToRelative(0.9f, 1.94f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.9f, 0.42f)
                lineToRelative(-3f, -6.5f)
                lineToRelative(-0.03f, -0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.13f, -0.5f)
                close()
                moveTo(3.6f, 8.87f)
                lineToRelative(1.27f, -1.26f)
                lineToRelative(-2.36f, -1.09f)
                lineToRelative(1.09f, 2.35f)
                close()
                moveTo(9.5f, 1f)
                curveToRelative(0.27f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(2.7f)
                lineTo(6.34f, 5.37f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.71f)
                lineTo(8.3f, 2f)
                horizontalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                horizontalLineToRelative(2.5f)
                close()
            }
        }.build()
        return _TextDirectionRotate315Right16!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionRotate315Right16: ImageVector? = null
