package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextDirectionHorizontalRight24: ImageVector
    get() {
        if (_TextDirectionHorizontalRight24 != null) {
            return _TextDirectionHorizontalRight24!!
        }
        _TextDirectionHorizontalRight24 = ImageVector.Builder(
            name = "TextDirectionHorizontalRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(3.05f, 12.97f)
                lineToRelative(3.76f, -9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.34f, -0.1f)
                lineToRelative(0.05f, 0.1f)
                lineToRelative(3.75f, 9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.35f, 0.65f)
                lineToRelative(-0.05f, -0.1f)
                lineToRelative(-1f, -2.52f)
                horizontalLineToRelative(-4.1f)
                lineToRelative(-1f, 2.52f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.88f, 0.45f)
                lineToRelative(-0.1f, -0.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.45f, -0.87f)
                lineToRelative(0.03f, -0.1f)
                close()
                moveTo(7.5f, 5.79f)
                lineTo(6.04f, 9.5f)
                horizontalLineToRelative(2.92f)
                lineTo(7.5f, 5.8f)
                close()
                moveTo(12f, 7.75f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(5.69f)
                lineToRelative(-0.72f, 0.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(2f, -2f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(0.72f, 0.72f)
                horizontalLineToRelative(-5.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                close()
                moveToRelative(-9f, 9.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(14.69f)
                lineToRelative(-0.72f, 0.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(2f, -2f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(0.72f, 0.72f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                close()
            }
        }.build()
        return _TextDirectionHorizontalRight24!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionHorizontalRight24: ImageVector? = null
