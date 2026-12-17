package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Attach48: ImageVector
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
                moveTo(38.94f, 9.49f)
                arcToRelative(9.46f, 9.46f, 0f, false, false, -13.6f, -0.2f)
                lineTo(6.13f, 28.64f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.78f, -1.76f)
                lineToRelative(19.2f, -19.33f)
                arcToRelative(11.96f, 11.96f, 0f, true, true, 16.9f, 16.91f)
                lineTo(22.96f, 41.8f)
                arcToRelative(7.59f, 7.59f, 0f, true, true, -10.58f, -10.87f)
                lineToRelative(15.26f, -14.58f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.72f, 1.8f)
                lineTo(14.11f, 32.73f)
                arcToRelative(5.09f, 5.09f, 0f, true, false, 7.1f, 7.3f)
                lineToRelative(17.5f, -17.35f)
                arcToRelative(9.46f, 9.46f, 0f, false, false, 0.23f, -13.2f)
                close()
            }
        }.build()
        return _Attach48!!
    }

@Suppress("ObjectPropertyName")
private var _Attach48: ImageVector? = null
