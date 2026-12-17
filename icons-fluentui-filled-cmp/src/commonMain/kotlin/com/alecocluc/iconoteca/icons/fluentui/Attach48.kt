package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Attach48: ImageVector
    get() {
        if (_Attach48 != null) {
            return _Attach48!!
        }
        _Attach48 = ImageVector.Builder(
            name = "Attach48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(38.5f, 9.69f)
                arcToRelative(8.85f, 8.85f, 0f, false, false, -12.55f, -0.16f)
                lineTo(6.55f, 28.57f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.1f, -2.14f)
                lineToRelative(19.4f, -19.04f)
                arcToRelative(11.85f, 11.85f, 0f, false, true, 16.64f, 16.89f)
                lineTo(22.74f, 41.83f)
                arcToRelative(7.52f, 7.52f, 0f, true, true, -10.5f, -10.76f)
                lineToRelative(15.22f, -14.65f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.08f, 2.16f)
                lineTo(14.32f, 33.23f)
                arcToRelative(4.52f, 4.52f, 0f, true, false, 6.31f, 6.46f)
                lineToRelative(17.75f, -17.54f)
                arcToRelative(8.85f, 8.85f, 0f, false, false, 0.12f, -12.46f)
                close()
            }
        }.build()
        return _Attach48!!
    }

@Suppress("ObjectPropertyName")
private var _Attach48: ImageVector? = null
