package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Incognito24: ImageVector
    get() {
        if (_Incognito24 != null) {
            return _Incognito24!!
        }
        _Incognito24 = ImageVector.Builder(
            name = "Incognito24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.38f, 4.5f)
                curveToRelative(-0.5f, 0f, -0.94f, 0.29f, -1.14f, 0.73f)
                lineTo(6.18f, 7.56f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.36f, -0.62f)
                lineToRelative(1.06f, -2.33f)
                arcTo(2.75f, 2.75f, 0f, false, true, 8.38f, 3f)
                horizontalLineToRelative(7.24f)
                curveToRelative(1.08f, 0f, 2.06f, 0.63f, 2.5f, 1.61f)
                lineToRelative(1.06f, 2.33f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.36f, 0.62f)
                lineToRelative(-1.06f, -2.33f)
                curveToRelative(-0.2f, -0.44f, -0.65f, -0.73f, -1.14f, -0.73f)
                horizontalLineTo(8.38f)
                close()
                moveToRelative(-1.88f, 9f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveToRelative(-4.5f, 3f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 8.97f, -0.5f)
                horizontalLineToRelative(2.06f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0.08f, 1.5f)
                horizontalLineTo(10.9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -8.89f, -1f)
                close()
                moveToRelative(15.5f, -3f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveTo(2.93f, 10.97f)
                curveToRelative(5.13f, -1.3f, 13f, -1.3f, 18.14f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.36f, -1.45f)
                curveToRelative(-5.37f, -1.36f, -13.5f, -1.36f, -18.86f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.36f, 1.45f)
                close()
            }
        }.build()
        return _Incognito24!!
    }

@Suppress("ObjectPropertyName")
private var _Incognito24: ImageVector? = null
