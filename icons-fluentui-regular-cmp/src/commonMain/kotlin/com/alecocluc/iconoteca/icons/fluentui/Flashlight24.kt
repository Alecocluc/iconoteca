package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Flashlight24: ImageVector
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
                moveTo(17.5f, 2f)
                arcTo(0.75f, 0.75f, 0f, false, false, 16f, 2f)
                verticalLineToRelative(1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(2f)
                close()
                moveToRelative(4.03f, 0.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(2f, -2f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                close()
                moveTo(8.03f, 17.03f)
                lineToRelative(1.5f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                close()
                moveTo(8.25f, 6f)
                verticalLineToRelative(4.69f)
                lineTo(3.03f, 15.9f)
                curveToRelative(-0.88f, 0.88f, -0.88f, 2.3f, 0f, 3.18f)
                lineToRelative(1.88f, 1.88f)
                curveToRelative(0.88f, 0.88f, 2.3f, 0.88f, 3.18f, 0f)
                lineToRelative(5.22f, -5.22f)
                horizontalLineTo(18f)
                curveToRelative(0.2f, 0f, 0.39f, -0.08f, 0.53f, -0.22f)
                lineToRelative(1.94f, -1.94f)
                curveToRelative(0.88f, -0.88f, 0.88f, -2.3f, 0f, -3.18f)
                lineToRelative(-6.88f, -6.88f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.18f, 0f)
                lineTo(8.47f, 5.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.22f, 0.53f)
                close()
                moveToRelative(3.22f, -1.4f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(6.88f, 6.87f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineTo(18f, 13.93f)
                lineTo(10.06f, 6f)
                lineToRelative(1.4f, -1.4f)
                close()
                moveTo(9.75f, 7.8f)
                lineToRelative(6.44f, 6.44f)
                horizontalLineTo(13.3f)
                lineToRelative(-3.56f, -3.56f)
                verticalLineTo(7.8f)
                close()
                moveTo(9f, 12.06f)
                lineTo(11.94f, 15f)
                lineToRelative(-4.91f, 4.9f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-1.88f, -1.87f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineTo(9f, 12.07f)
                close()
                moveTo(21f, 8f)
                horizontalLineToRelative(1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-1f)
                arcTo(0.75f, 0.75f, 0f, false, false, 21f, 8f)
                close()
            }
        }.build()
        return _Flashlight24!!
    }

@Suppress("ObjectPropertyName")
private var _Flashlight24: ImageVector? = null
