package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Pentagon48: ImageVector
    get() {
        if (_Pentagon48 != null) {
            return _Pentagon48!!
        }
        _Pentagon48 = ImageVector.Builder(
            name = "Pentagon48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.5f, 4.31f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 5f, 0f)
                lineToRelative(15.75f, 11.46f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 1.54f, 4.75f)
                lineToRelative(-6.01f, 18.54f)
                arcTo(4.25f, 4.25f, 0f, false, true, 33.73f, 42f)
                horizontalLineTo(14.27f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -4.04f, -2.94f)
                lineTo(4.2f, 20.52f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 1.54f, -4.75f)
                lineTo(21.5f, 4.3f)
                close()
                moveToRelative(3.53f, 2.02f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.06f, 0f)
                lineTo(7.22f, 17.8f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -0.63f, 1.96f)
                lineToRelative(6.01f, 18.54f)
                curveToRelative(0.24f, 0.72f, 0.91f, 1.2f, 1.67f, 1.2f)
                horizontalLineToRelative(19.46f)
                curveToRelative(0.76f, 0f, 1.44f, -0.48f, 1.67f, -1.2f)
                lineToRelative(6.02f, -18.54f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -0.64f, -1.96f)
                lineTo(25.03f, 6.33f)
                close()
            }
        }.build()
        return _Pentagon48!!
    }

@Suppress("ObjectPropertyName")
private var _Pentagon48: ImageVector? = null
