package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextDirectionRotate90Right24: ImageVector
    get() {
        if (_TextDirectionRotate90Right24 != null) {
            return _TextDirectionRotate90Right24!!
        }
        _TextDirectionRotate90Right24 = ImageVector.Builder(
            name = "TextDirectionRotate90Right24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(14.69f)
                lineToRelative(-0.72f, -0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(2f, 2f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-0.72f, 0.72f)
                verticalLineTo(3.75f)
                arcTo(0.75f, 0.75f, 0f, false, false, 6.75f, 3f)
                close()
                moveToRelative(4.28f, 0.05f)
                lineToRelative(9.5f, 3.76f)
                curveToRelative(0.6f, 0.23f, 0.63f, 1.04f, 0.1f, 1.34f)
                lineToRelative(-0.1f, 0.05f)
                lineToRelative(-9.5f, 3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.65f, -1.35f)
                lineToRelative(0.1f, -0.05f)
                lineToRelative(2.52f, -1f)
                verticalLineToRelative(-4.1f)
                lineToRelative(-2.52f, -1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.45f, -0.88f)
                lineToRelative(0.03f, -0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.87f, -0.45f)
                lineToRelative(0.1f, 0.03f)
                close()
                moveToRelative(7.18f, 4.45f)
                lineTo(14.5f, 6.04f)
                verticalLineToRelative(2.92f)
                lineToRelative(3.7f, -1.46f)
                close()
                moveToRelative(-2.71f, 5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(5.69f)
                lineToRelative(0.72f, -0.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-2f, 2f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(0.72f, 0.72f)
                verticalLineToRelative(-5.69f)
                close()
            }
        }.build()
        return _TextDirectionRotate90Right24!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionRotate90Right24: ImageVector? = null
