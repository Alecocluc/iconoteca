package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ErrorCircle12: ImageVector
    get() {
        if (_ErrorCircle12 != null) {
            return _ErrorCircle12!!
        }
        _ErrorCircle12 = ImageVector.Builder(
            name = "ErrorCircle12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 8.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                close()
                moveToRelative(0.26f, -4.84f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.98f, 0f)
                lineToRelative(0.01f, 0.09f)
                verticalLineToRelative(2.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(3.41f)
                close()
                moveTo(11f, 6f)
                arcTo(5f, 5f, 0f, true, true, 1f, 6f)
                arcToRelative(5f, 5f, 0f, false, true, 10f, 0f)
                close()
                moveToRelative(-1f, 0f)
                arcToRelative(4f, 4f, 0f, true, false, -8f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                close()
            }
        }.build()
        return _ErrorCircle12!!
    }

@Suppress("ObjectPropertyName")
private var _ErrorCircle12: ImageVector? = null
