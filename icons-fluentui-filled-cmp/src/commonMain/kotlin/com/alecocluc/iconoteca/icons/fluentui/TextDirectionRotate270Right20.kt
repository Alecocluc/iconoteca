package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextDirectionRotate270Right20: ImageVector
    get() {
        if (_TextDirectionRotate270Right20 != null) {
            return _TextDirectionRotate270Right20!!
        }
        _TextDirectionRotate270Right20 = ImageVector.Builder(
            name = "TextDirectionRotate270Right20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.22f, 5.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.06f)
                lineTo(6f, 5.56f)
                verticalLineToRelative(3.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(5.56f)
                lineToRelative(0.72f, 0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineToRelative(-2f, 2f)
                close()
                moveToRelative(7.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(0.72f, -0.72f)
                verticalLineToRelative(10.69f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.5f, 0f)
                verticalLineTo(5.56f)
                lineToRelative(0.72f, 0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineToRelative(-2f, 2f)
                close()
                moveTo(3f, 13.5f)
                curveToRelative(0f, -0.3f, 0.19f, -0.58f, 0.47f, -0.7f)
                lineToRelative(7.5f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0.56f, 1.4f)
                lineTo(9.5f, 12f)
                verticalLineToRelative(3f)
                lineToRelative(2.03f, 0.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.56f, 1.4f)
                lineToRelative(-7.5f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.47f, -0.7f)
                close()
                moveToRelative(2.77f, 0f)
                lineToRelative(2.23f, 0.9f)
                verticalLineToRelative(-1.8f)
                lineToRelative(-2.23f, 0.9f)
                close()
            }
        }.build()
        return _TextDirectionRotate270Right20!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionRotate270Right20: ImageVector? = null
