package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextDirectionRotate315Right16: ImageVector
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
                moveTo(14.25f, 6f)
                curveToRelative(0.42f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-0.69f)
                lineToRelative(-6.22f, 6.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(6.22f, -6.22f)
                horizontalLineToRelative(-0.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(2.5f)
                close()
                moveTo(1.22f, 5.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.82f, -0.16f)
                lineToRelative(6f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.58f, 1.38f)
                lineToRelative(-1.21f, -0.5f)
                lineToRelative(-1.82f, 1.8f)
                lineToRelative(0.51f, 1.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.38f, 0.58f)
                lineToRelative(-2.5f, -6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.16f, -0.82f)
                close()
                moveToRelative(2.59f, 3.53f)
                lineToRelative(0.94f, -0.94f)
                lineToRelative(-1.6f, -0.67f)
                lineToRelative(0.66f, 1.6f)
                close()
                moveTo(9.25f, 1f)
                curveToRelative(0.42f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-0.7f)
                lineTo(6.78f, 5.29f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineTo(7.44f, 2.5f)
                horizontalLineToRelative(-0.69f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                horizontalLineToRelative(2.5f)
                close()
            }
        }.build()
        return _TextDirectionRotate315Right16!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionRotate315Right16: ImageVector? = null
