package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextDirectionRotate315Right20: ImageVector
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
                moveTo(8f, 2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-0.69f)
                lineTo(8.28f, 6.78f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineTo(9.44f, 3.5f)
                horizontalLineToRelative(-0.7f)
                arcTo(0.75f, 0.75f, 0f, false, true, 8f, 2.75f)
                close()
                moveTo(3.09f, 6.58f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.01f, 1f)
                lineToRelative(4f, 8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.34f, -0.67f)
                lineToRelative(-1.09f, -2.18f)
                lineToRelative(1.9f, -1.9f)
                lineToRelative(2.18f, 1.1f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.68f, -1.35f)
                lineToRelative(-8f, -4f)
                close()
                moveToRelative(3.73f, 3.54f)
                lineToRelative(-1.2f, 1.2f)
                lineToRelative(-1.2f, -2.4f)
                lineToRelative(2.4f, 1.2f)
                close()
                moveTo(14.75f, 8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(0.69f)
                lineToRelative(-7.22f, 7.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(7.22f, -7.22f)
                verticalLineToRelative(0.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-2.5f)
                close()
            }
        }.build()
        return _TextDirectionRotate315Right20!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionRotate315Right20: ImageVector? = null
