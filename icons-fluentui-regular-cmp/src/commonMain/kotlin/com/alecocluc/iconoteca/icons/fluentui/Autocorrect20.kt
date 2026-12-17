package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Autocorrect20: ImageVector
    get() {
        if (_Autocorrect20 != null) {
            return _Autocorrect20!!
        }
        _Autocorrect20 = ImageVector.Builder(
            name = "Autocorrect20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.14f, 5.48f)
                arcToRelative(1f, 1f, 0f, false, true, 1.72f, 0f)
                lineTo(12.98f, 9f)
                horizontalLineToRelative(-0.48f)
                arcToRelative(3.75f, 3.75f, 0f, true, false, 2.3f, 1f)
                horizontalLineToRelative(2.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3.35f)
                lineToRelative(-2.44f, -4.03f)
                arcToRelative(2f, 2f, 0f, false, false, -3.42f, 0f)
                lineTo(2.07f, 15.24f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.86f, 0.52f)
                lineTo(9.14f, 5.48f)
                close()
                moveTo(12.25f, 10f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, 0f, 5.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, -5.5f)
                close()
            }
        }.build()
        return _Autocorrect20!!
    }

@Suppress("ObjectPropertyName")
private var _Autocorrect20: ImageVector? = null
