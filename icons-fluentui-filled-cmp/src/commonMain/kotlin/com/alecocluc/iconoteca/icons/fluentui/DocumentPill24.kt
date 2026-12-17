package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentPill24: ImageVector
    get() {
        if (_DocumentPill24 != null) {
            return _DocumentPill24!!
        }
        _DocumentPill24 = ImageVector.Builder(
            name = "DocumentPill24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 8f)
                verticalLineTo(2f)
                horizontalLineTo(5.5f)
                curveTo(4.67f, 2f, 4f, 2.67f, 4f, 3.5f)
                verticalLineToRelative(17f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(5.97f)
                lineToRelative(0.2f, -0.01f)
                arcToRelative(3.87f, 3.87f, 0f, false, true, 0.6f, -4.73f)
                lineToRelative(5f, -5f)
                arcTo(3.86f, 3.86f, 0f, false, true, 20f, 11.13f)
                verticalLineTo(10f)
                horizontalLineToRelative(-6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                close()
                moveToRelative(1.5f, 0f)
                verticalLineTo(2.5f)
                lineToRelative(6f, 6f)
                horizontalLineTo(14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(8.53f, 4.97f)
                arcToRelative(2.87f, 2.87f, 0f, false, false, -4.06f, 0f)
                lineToRelative(-5f, 5f)
                arcToRelative(2.87f, 2.87f, 0f, true, false, 4.06f, 4.06f)
                lineToRelative(5f, -5f)
                arcToRelative(2.87f, 2.87f, 0f, false, false, 0f, -4.06f)
                close()
                moveToRelative(-3f, 1.06f)
                arcToRelative(1.37f, 1.37f, 0f, true, true, 1.94f, 1.94f)
                lineTo(19f, 17.94f)
                lineTo(17.06f, 16f)
                lineToRelative(1.97f, -1.97f)
                close()
                moveToRelative(-2f, 4.94f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-1f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(1f, -1f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
            }
        }.build()
        return _DocumentPill24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentPill24: ImageVector? = null
