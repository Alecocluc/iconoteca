package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AlertOff24: ImageVector
    get() {
        if (_AlertOff24 != null) {
            return _AlertOff24!!
        }
        _AlertOff24 = ImageVector.Builder(
            name = "AlertOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(5.22f, 6.28f)
                lineToRelative(-3f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(18.5f, 18.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-3.28f, -3.28f)
                horizontalLineTo(15f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0.18f)
                verticalLineToRelative(-0.18f)
                horizontalLineTo(4.27f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.14f, -1.75f)
                lineTo(4.5f, 13.6f)
                verticalLineTo(9.5f)
                curveToRelative(0f, -1.15f, 0.26f, -2.24f, 0.72f, -3.21f)
                close()
                moveTo(15.94f, 17f)
                lineTo(6.36f, 7.43f)
                arcTo(6.02f, 6.02f, 0f, false, false, 6f, 9.5f)
                verticalLineToRelative(4.4f)
                lineTo(4.66f, 17f)
                horizontalLineToRelative(11.28f)
                close()
                moveToRelative(-2.44f, 1.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0.15f)
                verticalLineToRelative(-0.15f)
                close()
                moveToRelative(4.5f, -4.6f)
                lineToRelative(0.7f, 1.63f)
                lineToRelative(2.2f, 2.18f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -0.02f, -0.96f)
                lineToRelative(-1.38f, -3.16f)
                verticalLineTo(9.25f)
                arcTo(7.5f, 7.5f, 0f, false, false, 7.04f, 3.86f)
                lineToRelative(1.07f, 1.06f)
                arcTo(5.99f, 5.99f, 0f, false, true, 18f, 9.28f)
                verticalLineTo(13.91f)
                close()
            }
        }.build()
        return _AlertOff24!!
    }

@Suppress("ObjectPropertyName")
private var _AlertOff24: ImageVector? = null
