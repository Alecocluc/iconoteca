package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Flashlight24: ImageVector
    get() {
        if (_Flashlight24 != null) {
            return _Flashlight24!!
        }
        _Flashlight24 = ImageVector.Builder(
            name = "Flashlight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.75f, 1.25f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(1f)
                arcTo(0.75f, 0.75f, 0f, false, true, 16f, 3f)
                verticalLineTo(2f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(3.72f, 1.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 1.06f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(2f, -2f)
                close()
                moveTo(8.25f, 6.31f)
                verticalLineTo(9.2f)
                lineToRelative(6.56f, 6.56f)
                horizontalLineToRelative(2.88f)
                lineTo(8.25f, 6.31f)
                close()
                moveTo(19.06f, 15f)
                lineToRelative(1.4f, -1.4f)
                curveToRelative(0.89f, -0.89f, 0.89f, -2.31f, 0f, -3.2f)
                lineTo(13.6f, 3.54f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.18f, 0f)
                lineTo(9f, 4.93f)
                lineTo(19.06f, 15f)
                close()
                moveTo(13f, 16.06f)
                lineTo(7.94f, 11f)
                lineToRelative(-4.91f, 4.9f)
                curveToRelative(-0.88f, 0.89f, -0.88f, 2.31f, 0f, 3.2f)
                lineToRelative(1.88f, 1.87f)
                curveToRelative(0.88f, 0.88f, 2.3f, 0.88f, 3.18f, 0f)
                lineToRelative(4.91f, -4.9f)
                close()
                moveToRelative(-3.47f, -1.59f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(1.5f, -1.5f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
                moveTo(22f, 8f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(1f)
                arcTo(0.75f, 0.75f, 0f, false, true, 22f, 8f)
                close()
            }
        }.build()
        return _Flashlight24!!
    }

@Suppress("ObjectPropertyName")
private var _Flashlight24: ImageVector? = null
