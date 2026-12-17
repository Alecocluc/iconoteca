package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Play28: ImageVector
    get() {
        if (_Play28 != null) {
            return _Play28!!
        }
        _Play28 = ImageVector.Builder(
            name = "Play28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.38f, 4.68f)
                arcTo(1.25f, 1.25f, 0f, false, false, 7.5f, 5.76f)
                verticalLineToRelative(16.48f)
                curveToRelative(0f, 0.97f, 1.05f, 1.57f, 1.88f, 1.08f)
                lineToRelative(14.7f, -8.59f)
                arcToRelative(0.85f, 0.85f, 0f, false, false, 0f, -1.46f)
                lineToRelative(-14.7f, -8.6f)
                close()
                moveTo(6f, 5.76f)
                curveToRelative(0f, -2.13f, 2.3f, -3.45f, 4.14f, -2.38f)
                lineToRelative(14.7f, 8.6f)
                arcToRelative(2.35f, 2.35f, 0f, false, true, 0f, 4.05f)
                lineToRelative(-14.7f, 8.59f)
                arcTo(2.75f, 2.75f, 0f, false, true, 6f, 22.24f)
                verticalLineTo(5.76f)
                close()
            }
        }.build()
        return _Play28!!
    }

@Suppress("ObjectPropertyName")
private var _Play28: ImageVector? = null
