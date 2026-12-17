package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Mail24: ImageVector
    get() {
        if (_Mail24 != null) {
            return _Mail24!!
        }
        _Mail24 = ImageVector.Builder(
            name = "Mail24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 8.6f)
                verticalLineToRelative(8.15f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.07f, 3.24f)
                lineToRelative(-0.18f, 0.01f)
                horizontalLineTo(5.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.24f, -3.07f)
                lineTo(2f, 16.75f)
                verticalLineTo(8.61f)
                lineToRelative(9.65f, 5.05f)
                curveToRelative(0.22f, 0.12f, 0.48f, 0.12f, 0.7f, 0f)
                lineTo(22f, 8.61f)
                close()
                moveTo(5.25f, 4f)
                horizontalLineToRelative(13.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.23f, 2.92f)
                lineTo(12f, 12.15f)
                lineTo(2.02f, 6.92f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.04f, -2.91f)
                lineTo(5.25f, 4f)
                horizontalLineToRelative(13.5f)
                horizontalLineToRelative(-13.5f)
                close()
            }
        }.build()
        return _Mail24!!
    }

@Suppress("ObjectPropertyName")
private var _Mail24: ImageVector? = null
