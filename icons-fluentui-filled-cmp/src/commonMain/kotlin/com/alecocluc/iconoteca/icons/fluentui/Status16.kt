package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Status16: ImageVector
    get() {
        if (_Status16 != null) {
            return _Status16!!
        }
        _Status16 = ImageVector.Builder(
            name = "Status16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.35f, 1.65f)
                arcToRelative(2.27f, 2.27f, 0f, false, false, -3.2f, 0f)
                lineTo(6.9f, 5.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.12f, 0.2f)
                lineTo(5.53f, 9.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.63f, 0.63f)
                lineTo(9.9f, 9.22f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.2f, -0.12f)
                lineToRelative(4.24f, -4.25f)
                curveToRelative(0.89f, -0.88f, 0.89f, -2.32f, 0f, -3.2f)
                close()
                moveTo(13f, 7.63f)
                lineTo(13f, 8f)
                arcToRelative(5f, 5f, 0f, true, true, -4.63f, -4.99f)
                lineToRelative(0.88f, -0.88f)
                arcTo(6.02f, 6.02f, 0f, false, false, 2f, 8f)
                arcToRelative(6f, 6f, 0f, true, false, 11.87f, -1.25f)
                lineToRelative(-0.88f, 0.88f)
                close()
            }
        }.build()
        return _Status16!!
    }

@Suppress("ObjectPropertyName")
private var _Status16: ImageVector? = null
