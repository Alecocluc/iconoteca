package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Brain48: ImageVector
    get() {
        if (_Brain48 != null) {
            return _Brain48!!
        }
        _Brain48 = ImageVector.Builder(
            name = "Brain48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.13f, 4f)
                arcToRelative(6.1f, 6.1f, 0f, false, true, 3.62f, 1.19f)
                verticalLineToRelative(37.06f)
                arcToRelative(7.2f, 7.2f, 0f, false, true, -11.54f, -3.17f)
                lineToRelative(-0.38f, -1.14f)
                arcTo(7.75f, 7.75f, 0f, false, true, 8.6f, 23.17f)
                arcTo(7.48f, 7.48f, 0f, false, true, 13f, 10.02f)
                arcTo(6.12f, 6.12f, 0f, false, true, 19.13f, 4f)
                close()
                moveToRelative(9.75f, 0f)
                arcTo(6.12f, 6.12f, 0f, false, true, 35f, 10.02f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 4.4f, 13.15f)
                arcToRelative(7.75f, 7.75f, 0f, false, true, -2.23f, 14.77f)
                lineToRelative(-0.38f, 1.13f)
                arcToRelative(7.2f, 7.2f, 0f, false, true, -11.54f, 3.18f)
                verticalLineTo(5.19f)
                arcTo(6.1f, 6.1f, 0f, false, true, 28.88f, 4f)
                close()
            }
        }.build()
        return _Brain48!!
    }

@Suppress("ObjectPropertyName")
private var _Brain48: ImageVector? = null
