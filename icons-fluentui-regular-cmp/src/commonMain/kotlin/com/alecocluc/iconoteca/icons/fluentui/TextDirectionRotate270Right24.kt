package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextDirectionRotate270Right24: ImageVector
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
                moveTo(5.22f, 5.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.06f)
                lineTo(7f, 5.56f)
                verticalLineToRelative(3.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(5.56f)
                lineToRelative(0.72f, 0.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineToRelative(-2f, 2f)
                close()
                moveToRelative(7.75f, 15.73f)
                lineToRelative(-9.5f, -3.76f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.34f)
                lineToRelative(0.1f, -0.05f)
                lineToRelative(9.5f, -3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.65f, 1.35f)
                lineToRelative(-0.1f, 0.05f)
                lineToRelative(-2.52f, 1f)
                verticalLineToRelative(4.1f)
                lineToRelative(2.52f, 1f)
                curveToRelative(0.35f, 0.14f, 0.54f, 0.52f, 0.45f, 0.88f)
                lineToRelative(-0.03f, 0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.87f, 0.45f)
                lineToRelative(-0.1f, -0.03f)
                close()
                moveTo(5.79f, 16.5f)
                lineToRelative(3.71f, 1.46f)
                verticalLineToRelative(-2.92f)
                lineTo(5.8f, 16.5f)
                close()
                moveToRelative(8.93f, -10.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineToRelative(2f, -2f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(2f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineTo(18f, 5.56f)
                verticalLineToRelative(14.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(5.56f)
                lineToRelative(-0.72f, 0.72f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                close()
            }
        }.build()
        return _TextDirectionRotate270Right24!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionRotate270Right24: ImageVector? = null
