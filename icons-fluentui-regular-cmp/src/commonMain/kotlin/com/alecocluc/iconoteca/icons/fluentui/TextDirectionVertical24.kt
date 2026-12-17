package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextDirectionVertical24: ImageVector
    get() {
        if (_TextDirectionVertical24 != null) {
            return _TextDirectionVertical24!!
        }
        _TextDirectionVertical24 = ImageVector.Builder(
            name = "TextDirectionVertical24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(14.69f)
                lineToRelative(0.72f, -0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 1.06f)
                lineToRelative(-2f, 2f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(0.72f, 0.72f)
                verticalLineTo(3.75f)
                close()
                moveToRelative(5.55f, 9.22f)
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
                moveTo(16f, 5.79f)
                lineTo(14.54f, 9.5f)
                horizontalLineToRelative(2.92f)
                lineTo(16f, 5.8f)
                close()
                moveToRelative(0.25f, 8.21f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(3.69f)
                lineToRelative(-0.72f, -0.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(2f, 2f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-0.72f, 0.72f)
                verticalLineToRelative(-3.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _TextDirectionVertical24!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionVertical24: ImageVector? = null
